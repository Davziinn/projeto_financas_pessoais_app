package br.com.menezes.financas_app.conta.repository;

import br.com.menezes.financas_app.conta.entity.ContaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<ContaEntity, Long> {

    boolean existsBySequencialUsuarioAndNomeContaIgnoreCase (Long sequencialUsuario, String nomeConta);
}
