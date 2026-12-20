package br.com.menezes.financas_app.conta.dto;

import br.com.menezes.financas_app.conta.enums.TipoConta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CriarContaRequestDTO {

    @NotBlank(message = "O nome da conta é obrigatório")
    @Size(max = 80, message = "O nome da conta deve ter no máximo 80 caracteres")
    private String nomeConta;

    @NotNull(message = "O tipo da conta é obrigatório")
    private TipoConta tipoConta;

    private BigDecimal valorSaldoInicial;
}
