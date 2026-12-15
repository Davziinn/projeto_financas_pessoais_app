package br.com.menezes.financas_app.shared.config.security;

import java.util.Optional;

public interface JwtService {

    String gerarToken (Long sequencialUsuario);

    Optional<Long> extrairSequencialUsuario (String token);
}
