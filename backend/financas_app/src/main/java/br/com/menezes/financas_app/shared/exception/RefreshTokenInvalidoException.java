package br.com.menezes.financas_app.shared.exception;

public class RefreshTokenInvalidoException extends RuntimeException {
    public RefreshTokenInvalidoException() {
        super("Sessão inválida ou expirada. Faça login novamente.");
    }
}
