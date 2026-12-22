package br.com.menezes.financas_app.conta.mapper;

import br.com.menezes.financas_app.conta.dto.AtualizarContaRequestDTO;
import br.com.menezes.financas_app.conta.dto.ContaResponseDTO;
import br.com.menezes.financas_app.conta.dto.CriarContaRequestDTO;
import br.com.menezes.financas_app.conta.entity.ContaEntity;
import br.com.menezes.financas_app.conta.model.Conta;

public interface ContaMapper {

    Conta toModel (ContaEntity entity);
    ContaEntity toEntity (Conta model);
    ContaResponseDTO toDTO (Conta model);
    Conta toModel (CriarContaRequestDTO dto);
    Conta toModelAtualizar (AtualizarContaRequestDTO dto);
}
