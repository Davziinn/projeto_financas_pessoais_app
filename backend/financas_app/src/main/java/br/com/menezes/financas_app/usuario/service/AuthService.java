package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.usuario.dto.LoginRequestDTO;
import br.com.menezes.financas_app.usuario.dto.LoginResponseDTO;

public interface AuthService {

    LoginResponseDTO login (LoginRequestDTO login);
}
