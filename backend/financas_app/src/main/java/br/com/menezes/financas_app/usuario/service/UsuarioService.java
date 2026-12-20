package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.usuario.model.Usuario;


public interface UsuarioService {
    Usuario cadastrarUsuario(Usuario dadosUsuario);

    Usuario buscarUsuarioByEmail (String email);

    Usuario buscarUsuarioBySequencial (Long sequencialUsuario);
}
