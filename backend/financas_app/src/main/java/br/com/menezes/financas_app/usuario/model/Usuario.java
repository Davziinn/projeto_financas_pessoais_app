package br.com.menezes.financas_app.usuario.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Usuario {

    private Long sequencial;
    private String nomeUsuario;
    private String email;
    private String senhaHash;
    private boolean indicadorUsuario;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}
