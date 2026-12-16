package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.shared.config.security.jwt.JwtService;
import br.com.menezes.financas_app.shared.exception.CredenciaisInvalidasException;
import br.com.menezes.financas_app.usuario.dto.LoginRequestDTO;
import br.com.menezes.financas_app.usuario.dto.LoginResponseDTO;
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

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public LoginResponseDTO login(LoginRequestDTO login) {
        try {
            String email = login.getEmail().trim().toLowerCase(Locale.ROOT);

            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, login.getSenha()));

            Usuario usuario = (Usuario) authentication.getPrincipal();

            return new LoginResponseDTO(jwtService.gerarToken(usuario.getSequencial()), "Bearer ");
        } catch (AuthenticationException ex) {
            throw new CredenciaisInvalidasException();
        }
    }
}
