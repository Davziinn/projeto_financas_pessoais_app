package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.shared.exception.RefreshTokenInvalidoException;
import br.com.menezes.financas_app.usuario.mapper.RefreshTokenMapper;
import br.com.menezes.financas_app.usuario.model.RefreshToken;
import br.com.menezes.financas_app.usuario.repository.RefreshTokenRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private static final int TAMANHO_TOKEN_EM_BYTES = 32;

    @Value("${jwt.expiracao-refresh-dias}")
    private long expiracaoDias;

    private final SecureRandom secureRandom = new SecureRandom();
    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenMapper refreshTokenMapper;

    @Override
    @Transactional
    public String criarRefreshToken(Long sequencialUsuario) {
        String tokenPuro = gerarTokenAleatorio();

        RefreshToken refreshToken = RefreshToken
                .builder()
                .sequencialUsuario(sequencialUsuario)
                .tokenHash(calcularHash(tokenPuro))
                .expiraEm(calcularExpiracao())
                .build();

        refreshTokenRepository.save(refreshTokenMapper.toEntity(refreshToken));
        return tokenPuro;
    }

    @Override
    @Transactional
    public SessaoRenovada renovarSessao(String refreshToken) {
        RefreshToken atual = buscarRefreshAtivo(refreshToken)
                .orElseThrow(RefreshTokenInvalidoException::new);

        atual.cancelarToken(Instant.now());
        refreshTokenRepository.save(refreshTokenMapper.toEntity(atual));

        String novoToken = criarRefreshToken(atual.getSequencialUsuario());
        return new SessaoRenovada(atual.getSequencialUsuario(), novoToken);
    }

    @Override
    @Transactional
    public void cancelarRevogarRefresh(String refreshToken) {
        buscarRefreshPorTexto(refreshToken).ifPresent(token -> {
            token.cancelarToken(Instant.now());
            refreshTokenRepository.save(refreshTokenMapper.toEntity(token));
        });
    }

    private Optional<RefreshToken> buscarRefreshAtivo (String tokenPuro) {
        return buscarRefreshPorTexto(tokenPuro).filter(token -> token.estaAtivo(Instant.now()));
    }

    private Optional<RefreshToken> buscarRefreshPorTexto (String tokenPuro) {
        if (tokenPuro == null || tokenPuro.isBlank()) {
            return Optional.empty();
        }
        return refreshTokenRepository.findByTokenHash(calcularHash(tokenPuro))
                .map(refreshTokenMapper::toModel);
    }

    private Instant calcularExpiracao () {
        return Instant.now().plus(Duration.ofDays(expiracaoDias));
    }

    private String gerarTokenAleatorio () {
        byte[] bytes = new byte[TAMANHO_TOKEN_EM_BYTES];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private String calcularHash (String tokenPuro) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest(tokenPuro.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 indisponível", e);
        }
    }
}