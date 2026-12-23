package br.com.menezes.financas_app.conta.service;

import br.com.menezes.financas_app.conta.model.Conta;

import java.util.List;

public interface ContaService {

    /* CRIA UMA CONTA (HU04) */
    Conta criarConta (Long sequencialUsuario, Conta conta);

    /* LISTA CONTAS DO USUÁRIO (HU05) */
    List<Conta> listarContas (Long sequencialUsuario, boolean incluirInativas);

    /* ATUALIZAR CONTA (HU06) */
    Conta atualizarConta(Long sequencialUsuario, Long sequencialConta, Conta conta);

    /* INATIVAR CONTA (HU07) */
    Conta inativarConta (Long sequencialConta, Long sequencialUsuario);

    /* REATIVAR CONTA (HU07) */
    Conta reativarConta (Long sequencialConta, Long sequencialUsuario);
}
