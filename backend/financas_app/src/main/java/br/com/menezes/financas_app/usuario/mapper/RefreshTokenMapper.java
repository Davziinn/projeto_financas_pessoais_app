package br.com.menezes.financas_app.usuario.mapper;

import br.com.menezes.financas_app.usuario.entity.RefreshTokenEntity;
import br.com.menezes.financas_app.usuario.model.RefreshToken;

public interface RefreshTokenMapper {

    RefreshToken toModel(RefreshTokenEntity entity);

    RefreshTokenEntity toEntity(RefreshToken model);
}
