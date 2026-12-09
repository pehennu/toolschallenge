package com.br.toolschallenge.dto;

import com.br.toolschallenge.domain.Transacao;

public record TransacaoResponseDTO(
        String cartao,
        String id,
        DescricaoResponseDTO descricao,
        FormaPagamentoDTO formaPagamento
) {
    public static TransacaoResponseDTO fromDomain(Transacao transacao) {
        return new TransacaoResponseDTO(
                transacao.getCartao(),
                transacao.getId(),
                DescricaoResponseDTO.fromDomain(transacao.getDescricao()),
                FormaPagamentoDTO.fromDomain(transacao.getFormaPagamento())
        );
    }
}
