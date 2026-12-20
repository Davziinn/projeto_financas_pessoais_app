package br.com.menezes.financas_app.conta.service;

import br.com.menezes.financas_app.conta.mapper.ContaMapper;
import br.com.menezes.financas_app.conta.model.Conta;
import br.com.menezes.financas_app.conta.repository.ContaRepository;
import br.com.menezes.financas_app.shared.exception.ContaJaExisteException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContaServiceImpl implements ContaService {

    private final ContaRepository contaRepository;
    private final ContaMapper contaMapper;

    @Override
    @Transactional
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

    @Override
    public List<Conta> listarContas(Long sequencialUsuario, boolean incluirInativas) {
        exigeUsuario(sequencialUsuario);

        return buscarContasDoUsuario(sequencialUsuario, incluirInativas).stream()
                .map(conta -> conta.toBuilder()
                        .valorSaldoAtual(calcularSaldoAtual(conta))
                        .build())
                .toList();
    }

    private BigDecimal calcularSaldoAtual (Conta conta) {
        return conta.getValorSaldoAtual();
    }

    private BigDecimal normalizarSaldo (BigDecimal saldoInformado) {
        BigDecimal saldo = saldoInformado == null ? BigDecimal.ZERO : saldoInformado;
        return saldo.setScale(2, RoundingMode.UNNECESSARY);
    }

    private void exigeUsuario (Long sequencialUsuario) {
        if (sequencialUsuario == null) {
            throw new IllegalArgumentException("Usuário autenticado não identificado.");
        }
    }

    private List<Conta> buscarContasDoUsuario (Long sequencialUsuario, boolean incluirInativas) {
        return incluirInativas
                ? contaRepository.findBySequencialUsuarioOrderByNomeContaAsc(sequencialUsuario).stream().map(contaMapper::toModel).toList()
                : contaRepository.findBySequencialUsuarioAndIndicadorContaTrueOrderByNomeContaAsc(sequencialUsuario).stream().map(contaMapper::toModel).toList();
    }
}
