package br.com.menezes.financas_app.usuario.mapper;

import br.com.menezes.financas_app.usuario.entity.RefreshTokenEntity;
import br.com.menezes.financas_app.usuario.model.RefreshToken;
import org.springframework.stereotype.Component;

@Component
public class RefreshTokenMapperImpl implements RefreshTokenMapper {

    @Override
    public RefreshToken toModel(RefreshTokenEntity entity) {
        if (entity == null) return null;

        return new RefreshToken(
                entity.getSequencialRefreshToken(),
                entity.getSequencialUsuario(),
                entity.getTokenHash(),
                entity.getExpiraEm(),
                entity.getRevogadoEm(),
                entity.getCriadoEm(),
                entity.getAtualizadoEm()
        );
    }

    @Override
    public RefreshTokenEntity toEntity(RefreshToken model) {
        if (model == null) return null;

        return RefreshTokenEntity.builder()
                .sequencialRefreshToken(model.getSequencialRefreshToken())
                .sequencialUsuario(model.getSequencialUsuario())
                .tokenHash(model.getTokenHash())
                .expiraEm(model.getExpiraEm())
                .revogadoEm(model.getRevogadoEm())
                .criadoEm(model.getCriadoEm())
                .atualizadoEm(model.getAtualizadoEm())
                .build();
    }
}
