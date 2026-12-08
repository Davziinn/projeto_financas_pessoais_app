package br.com.menezes.financas_app.usuario.controller;

import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoRequestDTO;
import br.com.menezes.financas_app.usuario.dto.UsuarioCriadoResponseDTO;
import br.com.menezes.financas_app.usuario.mapper.UsuarioMapper;
import br.com.menezes.financas_app.usuario.service.UsuarioService;
import br.com.menezes.financas_app.usuario.model.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usuario")
@RequiredArgsConstructor
public class UsuarioControllerImpl implements UsuarioController{

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;

    @Override
    public ResponseEntity<UsuarioCriadoResponseDTO> cadastrar(UsuarioCriadoRequestDTO dto) {
        Usuario usuarioCadastrado = usuarioService.cadastrarUsuario(usuarioMapper.toModel(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioMapper.toDTO(usuarioCadastrado));
    }
}
