package com.br.toolschallenge.service.strategy;

import com.br.toolschallenge.domain.FormaPagamento;
import com.br.toolschallenge.domain.TipoPagamento;

public interface ValidacaoPagamentoStrategy {

    boolean suporta(TipoPagamento tipo);

    void validar(FormaPagamento formaPagamento);
}
