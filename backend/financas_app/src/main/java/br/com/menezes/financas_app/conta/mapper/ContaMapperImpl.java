package br.com.menezes.financas_app.conta.mapper;

import br.com.menezes.financas_app.conta.dto.AtualizarContaRequestDTO;
import br.com.menezes.financas_app.conta.dto.ContaResponseDTO;
import br.com.menezes.financas_app.conta.dto.CriarContaRequestDTO;
import br.com.menezes.financas_app.conta.entity.ContaEntity;
import br.com.menezes.financas_app.conta.model.Conta;
import org.springframework.stereotype.Component;

@Component
public class ContaMapperImpl implements ContaMapper {

    @Override
    public Conta toModel(ContaEntity entity) {
        if (entity == null) return null;

        return Conta.builder()
                .sequencialConta(entity.getSequencialConta())
                .sequencialUsuario(entity.getSequencialUsuario())
                .nomeConta(entity.getNomeConta())
                .tipoConta(entity.getTipoConta())
                .valorSaldoInicial(entity.getValorSaldoInicial())
                .indicadorConta(entity.isIndicadorConta())
                .dataCriacao(entity.getDataCriacao())
                .dataAtualizacao(entity.getDataAtualizacao())
                .build();
    }

    @Override
    public ContaEntity toEntity(Conta model) {
        if (model == null) return null;

        return ContaEntity.builder()
                .sequencialConta(model.getSequencialConta())
                .sequencialUsuario(model.getSequencialUsuario())
                .nomeConta(model.getNomeConta())
                .tipoConta(model.getTipoConta())
                .valorSaldoInicial(model.getValorSaldoInicial())
                .indicadorConta(model.isIndicadorConta())
                .dataCriacao(model.getDataCriacao())
                .dataAtualizacao(model.getDataAtualizacao())
                .build();
    }

    @Override
    public ContaResponseDTO toDTO(Conta model) {
        if (model == null) return null;

        return new ContaResponseDTO(
                model.getSequencialConta(),
                model.getNomeConta(),
                model.getTipoConta(),
                model.getValorSaldoInicial(),
                model.getValorSaldoAtual(),
                model.isIndicadorConta(),
                model.getDataCriacao()
        );
    }

    @Override
    public Conta toModel(CriarContaRequestDTO dto) {
        if (dto == null) return null;

        return Conta.builder()
                .nomeConta(dto.getNomeConta())
                .tipoConta(dto.getTipoConta())
                .valorSaldoInicial(dto.getValorSaldoInicial())
                .build();
    }

    @Override
    public Conta toModelAtualizar(AtualizarContaRequestDTO dto) {
        if (dto == null) return null;

        return Conta.builder()
                .nomeConta(dto.getNomeConta())
                .valorSaldoInicial(dto.getSaldoInicial())
                .build();
    }
}
