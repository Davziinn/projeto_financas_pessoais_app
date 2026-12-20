package br.com.menezes.financas_app.conta.controller;

import br.com.menezes.financas_app.conta.dto.ContaResponseDTO;
import br.com.menezes.financas_app.conta.dto.CriarContaRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface ContaController {

    @PostMapping
    ResponseEntity<ContaResponseDTO> cadastrarConta (@AuthenticationPrincipal Long sequencialUsuario, @Valid @RequestBody CriarContaRequestDTO request);

    @GetMapping
    ResponseEntity<List<ContaResponseDTO>> listarContas (@AuthenticationPrincipal Long sequencialUsuario, @RequestParam(defaultValue = "false") boolean incluirInativas);
}
