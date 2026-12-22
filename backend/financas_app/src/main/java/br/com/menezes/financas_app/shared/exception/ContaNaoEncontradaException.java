package br.com.menezes.financas_app.shared.exception;

public class ContaNaoEncontradaException extends RuntimeException {
    public ContaNaoEncontradaException() {
        super("Conta não encontrada.");
    }
}
