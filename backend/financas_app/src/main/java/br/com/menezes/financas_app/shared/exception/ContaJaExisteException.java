package br.com.menezes.financas_app.shared.exception;

public class ContaJaExisteException extends RuntimeException {
    public ContaJaExisteException() {
        super("Já existe uma conta com esse nome.");
    }
}
