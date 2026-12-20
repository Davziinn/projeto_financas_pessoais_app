package br.com.menezes.financas_app.usuario.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "TB_RTK")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class RefreshTokenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SQ_RTK")
    private Long sequencialRefreshToken;

    @Column(name = "SQ_USU", nullable = false, updatable = false)
    private Long sequencialUsuario;

    @Column(name = "TK_HSH", nullable = false, updatable = false, length = 64)
    private String tokenHash;

    @Column(name = "DT_EXP", nullable = false, updatable = false)
    private Instant expiraEm;

    @Column(name = "DT_REV")
    private Instant revogadoEm;

    @CreationTimestamp
    @Column(name = "DT_CRI", nullable = false, updatable = false)
    private Instant criadoEm;

    @UpdateTimestamp
    @Column(name = "DT_ATZ", nullable = false)
    private Instant atualizadoEm;
}
