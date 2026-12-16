package br.com.menezes.financas_app.usuario.dto;

public record LoginResponseDTO(
        String token,
        String tipo
) {
}
