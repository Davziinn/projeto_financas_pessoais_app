package br.com.menezes.financas_app.usuario.controller;

import br.com.menezes.financas_app.usuario.dto.LoginRequestDTO;
import br.com.menezes.financas_app.usuario.dto.LoginResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthController {

    @PostMapping("/login")
    ResponseEntity<LoginResponseDTO> realizarLogin (@Valid @RequestBody LoginRequestDTO dto);
}
