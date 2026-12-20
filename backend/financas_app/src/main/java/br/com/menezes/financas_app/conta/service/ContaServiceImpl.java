package br.com.menezes.financas_app.conta.service;

import br.com.menezes.financas_app.conta.mapper.ContaMapper;
import br.com.menezes.financas_app.conta.model.Conta;
import br.com.menezes.financas_app.conta.repository.ContaRepository;
import br.com.menezes.financas_app.shared.exception.ContaJaExisteException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class ContaServiceImpl implements ContaService {

    private final ContaRepository contaRepository;
    private final ContaMapper contaMapper;

    @Override
    public Conta criarConta(Long sequencialUsuario, Conta conta) {
        String nomeSemEspacos = conta.getNomeConta().trim();

        boolean contaExiste = contaRepository.existsBySequencialUsuarioAndNomeContaIgnoreCase(sequencialUsuario, nomeSemEspacos);

        if (contaExiste) {
            throw new ContaJaExisteException();
        }

        Conta contaSalva = Conta.builder()
                .sequencialUsuario(sequencialUsuario)
                .nomeConta(nomeSemEspacos)
                .tipoConta(conta.getTipoConta())
                .valorSaldoInicial(normalizarSaldo(conta.getValorSaldoInicial()))
                .indicadorConta(true)
                .build();

        return contaMapper.toModel(contaRepository.save(contaMapper.toEntity(contaSalva)));
    }

    private BigDecimal normalizarSaldo (BigDecimal saldoInformado) {
        BigDecimal saldo = saldoInformado == null ? BigDecimal.ZERO : saldoInformado;
        return saldo.setScale(2, RoundingMode.UNNECESSARY);
    }
}
