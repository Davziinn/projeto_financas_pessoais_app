package br.com.menezes.financas_app.conta.dto;

import br.com.menezes.financas_app.conta.enums.TipoConta;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ContaResponseDTO(
        Long sequencialConta,
        String nomeConta,
        TipoConta tipoConta,
        BigDecimal valorSaldoInicial,
        BigDecimal valorSaldoAtual,
        boolean indicadorConta,
        LocalDateTime dataCriacao
) {
}
