package br.com.menezes.financas_app.usuario.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class RefreshTokenRequestDTO {

    @NotBlank(message = "O refresh token é obrigatório.")
    private String refreshToken;

    @Override
    public String toString() {
        return "RefreshTokenRequest[]";
    }
}
