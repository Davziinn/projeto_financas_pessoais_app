package br.com.menezes.financas_app.conta.controller;

import br.com.menezes.financas_app.conta.dto.ContaResponseDTO;
import br.com.menezes.financas_app.conta.dto.CriarContaRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface ContaController {

    @PostMapping
    ResponseEntity<ContaResponseDTO> cadastrarConta (@AuthenticationPrincipal Long sequencialUsuario, @Valid @RequestBody CriarContaRequestDTO request);
}
