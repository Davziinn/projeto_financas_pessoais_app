package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.shared.exception.EmailJaCadastradoException;
import br.com.menezes.financas_app.usuario.mapper.UsuarioMapper;
import br.com.menezes.financas_app.usuario.model.Usuario;
import br.com.menezes.financas_app.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    public Usuario cadastrarUsuario(Usuario dadosUsuario) {
        boolean emailJaCadastrado = usuarioRepository.existsByEmail(dadosUsuario.getEmail());

        if (emailJaCadastrado) {
            throw new EmailJaCadastradoException("Já existe um usuário cadastrado com esse email");
        }

        return usuarioMapper.toModel(usuarioRepository.save(usuarioMapper.toEntity(dadosUsuario)));
    }
}
