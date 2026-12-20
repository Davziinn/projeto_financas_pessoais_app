package br.com.menezes.financas_app.conta.repository;

import br.com.menezes.financas_app.conta.entity.ContaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContaRepository extends JpaRepository<ContaEntity, Long> {

    boolean existsBySequencialUsuarioAndNomeContaIgnoreCase (Long sequencialUsuario, String nomeConta);

    List<ContaEntity> findBySequencialUsuarioOrderByNomeContaAsc (Long sequencialUsuario);

    List<ContaEntity> findBySequencialUsuarioAndIndicadorContaTrueOrderByNomeContaAsc (Long sequencialUsuario);
}
