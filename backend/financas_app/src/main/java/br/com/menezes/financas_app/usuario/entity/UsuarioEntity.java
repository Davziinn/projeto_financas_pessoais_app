package br.com.menezes.financas_app.usuario.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_USU")
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Data
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SQ_USU")
    private Long sequencial;

    @Column(name = "NM_USU", nullable = false, length = 120)
    private String nome;

    @Column(name = "EM_USU", nullable = false, length = 160)
    private String email;

    @Column(name = "SN_HSH", nullable = false, length = 100)
    private String senhaHash;

    @Builder.Default
    @Column(name = "ID_USU", nullable = false)
    private boolean indicadorUsuario = true;

    @CreationTimestamp
    @Column(name = "DT_CRI", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column(name = "DT_ATZ", nullable = false)
    private LocalDateTime atualizadoEm;
}
