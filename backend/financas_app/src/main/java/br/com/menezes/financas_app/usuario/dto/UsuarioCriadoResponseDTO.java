package br.com.menezes.financas_app.usuario.dto;

public record UsuarioCriadoResponseDTO(
        Long sequencial,
        String nomeUsuario,
        boolean indicadorUsuario
) {
}
