package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.usuario.dto.LoginRequestDTO;
import br.com.menezes.financas_app.usuario.dto.LoginResponseDTO;
import br.com.menezes.financas_app.usuario.dto.RefreshTokenRequestDTO;

public interface AuthService {

    LoginResponseDTO login (LoginRequestDTO login);

    LoginResponseDTO revonarSessao (RefreshTokenRequestDTO refreshToken);

    void logout (RefreshTokenRequestDTO refreshToken);
}
