package br.com.menezes.financas_app.usuario.mapper;

import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoRequestDTO;
import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoResponseDTO;
import br.com.menezes.financas_app.usuario.entity.UsuarioEntity;
import br.com.menezes.financas_app.usuario.model.Usuario;

public interface UsuarioMapper {

    Usuario toModel (UsuarioEntity entity);

    UsuarioEntity toEntity (Usuario model);

    UsuarioCriadoResponseDTO toDTO (Usuario model);

    Usuario toModel (UsuarioCriadoRequestDTO dto);

}
