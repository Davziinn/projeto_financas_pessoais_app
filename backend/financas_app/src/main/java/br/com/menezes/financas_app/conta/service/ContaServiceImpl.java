package br.com.menezes.financas_app.conta.service;

import br.com.menezes.financas_app.conta.mapper.ContaMapper;
import br.com.menezes.financas_app.conta.model.Conta;
import br.com.menezes.financas_app.conta.repository.ContaRepository;
import br.com.menezes.financas_app.shared.exception.ContaJaExisteException;
import br.com.menezes.financas_app.shared.exception.ContaNaoEncontradaException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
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

        return buscarContasAtivasOuInativasDoUsuario(sequencialUsuario, incluirInativas).stream()
                .map(conta -> conta.toBuilder()
                        .valorSaldoAtual(calcularSaldoAtual(conta))
                        .build())
                .toList();
    }

    @Override
    public Conta atualizarConta(Long sequencialUsuario, Long sequencialConta, Conta conta) {
        exigeUsuario(sequencialUsuario);

        Conta contaEncontrada = buscarContaDoUsuario(sequencialConta, sequencialUsuario);

        verificaExistenciaConta(contaEncontrada);

        Conta contaAtualizada = contaEncontrada
                .toBuilder()
                .nomeConta(conta.getNomeConta() != null ? conta.getNomeConta() : contaEncontrada.getNomeConta())
                .valorSaldoInicial(conta.getValorSaldoInicial() != null ? conta.getValorSaldoInicial() : contaEncontrada.getValorSaldoInicial())
                .dataAtualizacao(LocalDateTime.now())
                .build();

        return contaMapper.toModel(contaRepository.save(contaMapper.toEntity(contaAtualizada)));
    }

    @Override
    public Conta inativarConta(Long sequencialConta, Long sequencialUsuario) {
        Conta contaEncontrada = buscarContaDoUsuario(sequencialConta, sequencialUsuario);
        contaEncontrada.inativar();
        return contaMapper.toModel(contaRepository.save(contaMapper.toEntity(contaEncontrada)));
    }

    @Override
    public Conta reativarConta(Long sequencialConta, Long sequencialUsuario) {
        Conta contaEncontrada = buscarContaDoUsuario(sequencialConta, sequencialUsuario);
        contaEncontrada.reativar();
        return contaMapper.toModel(contaRepository.save(contaMapper.toEntity(contaEncontrada)));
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

    private Conta buscarContaDoUsuario (Long sequencialConta, Long sequenciaUsuario) {
        exigeUsuario(sequenciaUsuario);

        return contaMapper.toModel(contaRepository.findBySequencialContaAndSequencialUsuario(sequencialConta, sequenciaUsuario).orElseThrow(
                ContaNaoEncontradaException::new
        ));
    }

    private List<Conta> buscarContasAtivasOuInativasDoUsuario (Long sequencialUsuario, boolean incluirInativas) {
        return incluirInativas
                ? contaRepository.findBySequencialUsuarioOrderByNomeContaAsc(sequencialUsuario).stream().map(contaMapper::toModel).toList()
                : contaRepository.findBySequencialUsuarioAndIndicadorContaTrueOrderByNomeContaAsc(sequencialUsuario).stream().map(contaMapper::toModel).toList();
    }

    private void verificaExistenciaConta (Conta conta) {
        boolean contaJaExiste = contaRepository.existsBySequencialUsuarioAndNomeContaIgnoreCaseAndSequencialContaNot(conta.getSequencialUsuario(), conta.getNomeConta(), conta.getSequencialConta());

        if (contaJaExiste) {
            throw new ContaNaoEncontradaException();
        }
    }
}
