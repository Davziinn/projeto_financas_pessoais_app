package br.com.menezes.financas_app.usuario.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class RefreshToken {

    private Long sequencialRefreshToken;
    private Long sequencialUsuario;
    private String tokenHash;
    private Instant expiraEm;
    private Instant revogadoEm;
    private Instant criadoEm;
    private Instant atualizadoEm;

    public boolean estaAtivo (Instant agora) {
        return this.revogadoEm == null && this.expiraEm.isAfter(agora);
    }

    public void cancelarToken (Instant agora) {
        if (this.revogadoEm == null) {
            this.revogadoEm = agora;
        }
    }
}
