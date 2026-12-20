package br.com.menezes.financas_app.usuario.dto;

public record LoginResponseDTO(
        String token,
        String refreshToken,
        String tipo
) {
    @Override
    public String toString() {
        return "LoginResponse[tipo=" + tipo + "]";
    }
}
