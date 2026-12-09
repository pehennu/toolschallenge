package com.br.toolschallenge.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum TipoPagamento {
    AVISTA("AVISTA"),
    PARCELADO_LOJA("PARCELADO LOJA"),
    PARCELADO_EMISSOR("PARCELADO EMISSOR");

    private final String descricao;

    TipoPagamento(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }

    @JsonCreator
    public static TipoPagamento fromDescricao(String valor) {
        if (valor == null) {
            return null;
        }
        return Arrays.stream(values())
                .filter(tipo -> tipo.descricao.equalsIgnoreCase(valor.trim()) || tipo.name().equalsIgnoreCase(valor.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Tipo de pagamento inválido: '" + valor + "'. Valores aceitos: AVISTA, PARCELADO LOJA, PARCELADO EMISSOR"
                ));
    }
}