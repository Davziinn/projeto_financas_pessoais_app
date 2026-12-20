package br.com.menezes.financas_app.usuario.service;

public interface RefreshTokenService {

    String criarRefreshToken (Long sequencialUsuario);

    SessaoRenovada renovarSessao (String refreshToken);

    void cancelarRevogarRefresh (String refreshToken);

    record SessaoRenovada (Long sequencialUsuario, String refreshToken) {
        @Override
        public String toString () {
            return "SessaoRenovada[sequencialUsuario=" + sequencialUsuario + "]";
        }
    }
}
