package br.com.menezes.financas_app.usuario.repository;

import br.com.menezes.financas_app.usuario.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

    boolean existsByEmail (String email);

    Optional<UsuarioEntity> findByEmail (String email);
}
