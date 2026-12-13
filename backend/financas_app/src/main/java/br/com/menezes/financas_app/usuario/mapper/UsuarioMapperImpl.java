package br.com.menezes.financas_app.usuario.mapper;

import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoRequestDTO;
import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoResponseDTO;
import br.com.menezes.financas_app.usuario.entity.UsuarioEntity;
import br.com.menezes.financas_app.usuario.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapperImpl implements UsuarioMapper {


    @Override
    public Usuario toModel(UsuarioEntity entity) {
        return new Usuario(
                entity.getSequencial(),
                entity.getNome(),
                entity.getEmail(),
                entity.getSenhaHash(),
                entity.isIndicadorUsuario(),
                entity.getCriadoEm(),
                entity.getAtualizadoEm()
        );
    }

    @Override
    public UsuarioEntity toEntity(Usuario model) {
        return new UsuarioEntity(
                model.getSequencial(),
                model.getNomeUsuario(),
                model.getEmail(),
                model.getSenhaHash(),
                model.isIndicadorUsuario(),
                model.getDataCriacao(),
                model.getDataAtualizacao()
        );
    }

    @Override
    public UsuarioCriadoResponseDTO toDTO(Usuario model) {
        return new UsuarioCriadoResponseDTO(
                model.getSequencial(),
                model.getNomeUsuario(),
                model.isIndicadorUsuario()
        );
    }

    @Override
    public Usuario toModel(UsuarioCriadoRequestDTO dto) {
        Usuario model = new Usuario();

        model.setNomeUsuario(dto.getNomeUsuario());
        model.setEmail(dto.getEmail());
        model.setSenhaHash(dto.getSenha());

        return model;
    }
}
