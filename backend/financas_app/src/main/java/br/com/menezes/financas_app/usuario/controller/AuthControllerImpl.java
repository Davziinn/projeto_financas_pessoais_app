package br.com.menezes.financas_app.usuario.controller;

import br.com.menezes.financas_app.usuario.dto.LoginRequestDTO;
import br.com.menezes.financas_app.usuario.dto.LoginResponseDTO;
import br.com.menezes.financas_app.usuario.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {

    private final AuthService authService;

    @Override
    public ResponseEntity<LoginResponseDTO> realizarLogin(LoginRequestDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}
