package br.com.menezes.financas_app.conta.repository;

import br.com.menezes.financas_app.conta.entity.ContaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContaRepository extends JpaRepository<ContaEntity, Long> {

    boolean existsBySequencialUsuarioAndNomeContaIgnoreCase (Long sequencialUsuario, String nomeConta);

    Optional<ContaEntity> findBySequencialContaAndSequencialUsuario(Long sequencialConta, Long sequencialUsuario);

    boolean existsBySequencialUsuarioAndNomeContaIgnoreCaseAndSequencialContaNot (Long sequencialUsuario, String nomeConta, Long sequencialConta);

    List<ContaEntity> findBySequencialUsuarioOrderByNomeContaAsc (Long sequencialUsuario);

    List<ContaEntity> findBySequencialUsuarioAndIndicadorContaTrueOrderByNomeContaAsc (Long sequencialUsuario);
}
