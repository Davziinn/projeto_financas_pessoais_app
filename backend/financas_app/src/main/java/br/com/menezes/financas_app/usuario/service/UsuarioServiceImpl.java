package br.com.menezes.financas_app.usuario.service;

import br.com.menezes.financas_app.shared.exception.EmailJaCadastradoException;
import br.com.menezes.financas_app.shared.exception.UsuarioNaoEncontradoException;
import br.com.menezes.financas_app.usuario.mapper.UsuarioMapper;
import br.com.menezes.financas_app.usuario.model.Usuario;
import br.com.menezes.financas_app.usuario.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    private final PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public Usuario cadastrarUsuario(Usuario dadosUsuario) {
        boolean emailJaCadastrado = usuarioRepository.existsByEmail(dadosUsuario.getEmail());

        if (emailJaCadastrado) {
            throw new EmailJaCadastradoException("Já existe um usuário cadastrado com esse email");
        }

        dadosUsuario = dadosUsuario.toBuilder()
                .senhaHash(passwordEncoder.encode(dadosUsuario.getSenhaHash()))
                .indicadorUsuario(true)
                .build();

        return usuarioMapper.toModel(usuarioRepository.save(usuarioMapper.toEntity(dadosUsuario)));
    }

    @Override
    public Usuario buscarUsuarioByEmail(String email) {
        return usuarioMapper.toModel(usuarioRepository.findByEmail(email).orElseThrow(
                () -> new UsernameNotFoundException("Usuário não encontrado para esse email")
        ));
    }

    @Override
    public Usuario buscarUsuarioBySequencial(Long sequencialUsuario) {
        return usuarioMapper.toModel(usuarioRepository.findById(sequencialUsuario).orElseThrow(
                () -> new UsuarioNaoEncontradoException("Usuário não encontrado")
        ));
    }
}
