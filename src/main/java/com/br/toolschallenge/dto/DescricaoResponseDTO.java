package com.br.toolschallenge.dto;

import com.br.toolschallenge.domain.Descricao;
import com.br.toolschallenge.domain.StatusTransacao;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DescricaoResponseDTO(
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal valor,

        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        LocalDateTime dataHora,

        String estabelecimento,
        String nsu,
        String codigoAutorizacao,
        StatusTransacao status
) {
    public static DescricaoResponseDTO fromDomain(Descricao descricao) {
        return new DescricaoResponseDTO(
                descricao.getValor().setScale(2, java.math.RoundingMode.HALF_UP),
                descricao.getDataHora(),
                descricao.getEstabelecimento(),
                descricao.getNsu(),
                descricao.getCodigoAutorizacao(),
                descricao.getStatus()
        );
    }
}
