package br.com.menezes.financas_app.shared.config.security.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.Date;
import java.util.Optional;

@Service
public class JwtServiceImpl implements JwtService {

    private final SecretKey secretKey;
    private final long expirationMinutes;

    public JwtServiceImpl (@Value("${jwt.secret}") String secretKeyBase64, @Value("${jwt.expiracao-minutos}") long expirationMinutes) {
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKeyBase64));
        this.expirationMinutes = Duration.ofMinutes(expirationMinutes).toMillis();
    }

    @Override
    public String gerarToken(Long sequencialUsuario) {
        Date agora = new Date();
        return Jwts.builder()
                .subject(String.valueOf(sequencialUsuario))
                .issuedAt(agora)
                .expiration(new Date(agora.getTime() + expirationMinutes))
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }

    @Override
    public Optional<Long> extrairSequencialUsuario(String token) {

        try {
            String subject = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();

            return Optional.of(Long.valueOf(subject));
        } catch (JwtException | IllegalArgumentException e) {
            return Optional.empty();
        }
    }
}
