package com.br.toolschallenge.domain;

import lombok.Getter;

import java.util.Objects;

@Getter
public class FormaPagamento {

    private final TipoPagamento tipo;
    private final Integer parcelas;

    public FormaPagamento(TipoPagamento tipo, Integer parcelas) {
        this.tipo = Objects.requireNonNull(tipo, "Tipo de pagamento é obrigatório");
        this.parcelas = Objects.requireNonNull(parcelas, "Quantidade de parcelas é obrigatória");
    }
}