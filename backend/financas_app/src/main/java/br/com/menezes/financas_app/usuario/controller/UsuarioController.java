package br.com.menezes.financas_app.usuario.controller;

import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoRequestDTO;
import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface UsuarioController {

    @PostMapping
    ResponseEntity<UsuarioCriadoResponseDTO> cadastrar (@Valid @RequestBody UsuarioCriadoRequestDTO dto);
}
