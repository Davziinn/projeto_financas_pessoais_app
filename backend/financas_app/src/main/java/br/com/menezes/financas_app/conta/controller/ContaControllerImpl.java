package br.com.menezes.financas_app.conta.controller;

import br.com.menezes.financas_app.conta.dto.ContaResponseDTO;
import br.com.menezes.financas_app.conta.dto.CriarContaRequestDTO;
import br.com.menezes.financas_app.conta.mapper.ContaMapper;
import br.com.menezes.financas_app.conta.model.Conta;
import br.com.menezes.financas_app.conta.service.ContaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/conta")
@RequiredArgsConstructor
public class ContaControllerImpl implements ContaController {

    private final ContaService contaService;
    private final ContaMapper contaMapper;

    @Override
    public ResponseEntity<ContaResponseDTO> cadastrarConta(@AuthenticationPrincipal Long sequencialUsuario, CriarContaRequestDTO request) {
        Conta contaCriada = contaService.criarConta(sequencialUsuario, contaMapper.toModel(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(contaMapper.toDTO(contaCriada));
    }

    @Override
    public ResponseEntity<List<ContaResponseDTO>> listarContas(@AuthenticationPrincipal Long sequencialUsuario, boolean incluirInativas) {
        return ResponseEntity.ok(contaService.listarContas(sequencialUsuario, incluirInativas).stream().map(contaMapper::toDTO).toList());
    }
}
