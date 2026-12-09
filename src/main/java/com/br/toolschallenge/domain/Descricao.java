package com.br.toolschallenge.domain;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Descricao {

    private final BigDecimal valor;
    private final LocalDateTime dataHora;
    private final String estabelecimento;
    private final String nsu;
    private final String codigoAutorizacao;
    private StatusTransacao status;

    public Descricao(BigDecimal valor,
                     LocalDateTime dataHora,
                     String estabelecimento,
                     String nsu,
                     String codigoAutorizacao,
                     StatusTransacao status) {
        this.valor = Objects.requireNonNull(valor, "Valor é obrigatório");
        this.dataHora = Objects.requireNonNull(dataHora, "Data e hora são obrigatórias");
        this.estabelecimento = Objects.requireNonNull(estabelecimento, "Estabelecimento é obrigatório");
        this.nsu = nsu;
        this.codigoAutorizacao = codigoAutorizacao;
        this.status = Objects.requireNonNull(status, "Status é obrigatório");
    }

    public void atualizarStatus(StatusTransacao novoStatus) {
        this.status = Objects.requireNonNull(novoStatus);
    }
}
