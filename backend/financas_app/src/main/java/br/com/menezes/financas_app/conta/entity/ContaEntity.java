package br.com.menezes.financas_app.conta.entity;

import br.com.menezes.financas_app.conta.enums.TipoConta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_CNT")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder(toBuilder = true)
public class ContaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SQ_CNT")
    private Long sequencialConta;

    @Column(name = "SQ_USU", nullable = false, updatable = false)
    private Long sequencialUsuario;

    @Column(name = "NM_CNT", nullable = false, length = 80)
    private String nomeConta;

    @Enumerated(EnumType.STRING)
    @Column(name = "TP_CNT", nullable = false, updatable = false, length = 20)
    private TipoConta tipoConta;

    @Column(name = "VR_SLD_INI", nullable = false, precision = 15, scale = 2)
    private BigDecimal valorSaldoInicial;

    @Column(name = "ID_CNT", nullable = false)
    private boolean indicadorConta;

    @CreationTimestamp
    @Column(name = "DT_CRI", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    @Column(name = "DT_ATZ", nullable = false)
    private LocalDateTime dataAtualizacao;
}
