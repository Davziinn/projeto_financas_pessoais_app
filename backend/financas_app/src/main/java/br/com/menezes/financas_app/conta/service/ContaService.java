package br.com.menezes.financas_app.conta.service;

import br.com.menezes.financas_app.conta.model.Conta;

public interface ContaService {

    /* CRIA UMA CONTA (HU04) */
    Conta criarConta (Long sequencialUsuario, Conta conta);
}
