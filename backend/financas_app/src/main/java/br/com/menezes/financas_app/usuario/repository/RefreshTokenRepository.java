package br.com.menezes.financas_app.usuario.repository;

import br.com.menezes.financas_app.usuario.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {

    Optional<RefreshTokenEntity> findByTokenHash (String tokenHash);
}
