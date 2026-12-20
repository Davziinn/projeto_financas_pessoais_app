package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.shared.config.security.jwt.JwtService;
import br.com.menezes.financas_app.shared.exception.CredenciaisInvalidasException;
import br.com.menezes.financas_app.shared.exception.RefreshTokenInvalidoException;
import br.com.menezes.financas_app.usuario.dto.LoginRequestDTO;
import br.com.menezes.financas_app.usuario.dto.LoginResponseDTO;
import br.com.menezes.financas_app.usuario.dto.RefreshTokenRequestDTO;
import br.com.menezes.financas_app.usuario.model.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.security.core.AuthenticationException;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final String TIPO_TOKEN = "Bearer ";

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UsuarioService usuarioService;

    @Override
    public LoginResponseDTO login(LoginRequestDTO login) {
        try {
            String email = login.getEmail().trim().toLowerCase(Locale.ROOT);

            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, login.getSenha()));

            Usuario usuario = (Usuario) authentication.getPrincipal();

            return montarResponse(usuario.getSequencial(), refreshTokenService.criarRefreshToken(usuario.getSequencial()));
        } catch (AuthenticationException ex) {
            throw new CredenciaisInvalidasException();
        }
    }

    @Override
    public LoginResponseDTO revonarSessao(RefreshTokenRequestDTO refreshToken) {
        RefreshTokenService.SessaoRenovada sessao = refreshTokenService.renovarSessao(refreshToken.getRefreshToken());

        boolean usuarioAtivo = usuarioService.buscarUsuarioBySequencial(sessao.sequencialUsuario()).isEnabled();

        if (!usuarioAtivo) {
            refreshTokenService.cancelarRevogarRefresh(sessao.refreshToken());
            throw new RefreshTokenInvalidoException();
        }

        return montarResponse(sessao.sequencialUsuario(), sessao.refreshToken());
    }

    @Override
    public void logout(RefreshTokenRequestDTO refreshToken) {
        refreshTokenService.cancelarRevogarRefresh(refreshToken.getRefreshToken());
    }

    private LoginResponseDTO montarResponse (Long sequencialUsuario, String refreshToken) {
        return new LoginResponseDTO(jwtService.gerarToken(sequencialUsuario), refreshToken, TIPO_TOKEN);
    }
}
