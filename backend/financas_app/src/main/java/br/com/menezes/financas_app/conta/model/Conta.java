package br.com.menezes.financas_app.conta.model;

import br.com.menezes.financas_app.conta.enums.TipoConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Conta {

    private Long sequencialConta;
    private Long sequencialUsuario;
    private String nomeConta;
    private TipoConta tipoConta;

    @Builder.Default
    private BigDecimal valorSaldoInicial = BigDecimal.ZERO;

    private BigDecimal valorSaldoAtual;

    @Builder.Default
    private boolean indicadorConta = true;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    public void inativar() {
        this.indicadorConta = false;
    }

    public void reativar() {
        this.indicadorConta = true;
    }
}
