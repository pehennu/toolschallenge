package com.br.toolschallenge.service.strategy;

import com.br.toolschallenge.domain.FormaPagamento;
import com.br.toolschallenge.domain.TipoPagamento;
import com.br.toolschallenge.exception.RegraNegocioException;
import org.springframework.stereotype.Component;

@Component
public class PagamentoParceladoStrategy implements ValidacaoPagamentoStrategy {

    @Override
    public boolean suporta(TipoPagamento tipo) {
        return tipo == TipoPagamento.PARCELADO_LOJA || tipo == TipoPagamento.PARCELADO_EMISSOR;
    }

    @Override
    public void validar(FormaPagamento formaPagamento) {
        if (formaPagamento.getParcelas() < 2) {
            throw new RegraNegocioException("Pagamentos parcelados devem possuir 2 ou mais parcelas.");
        }
    }
}
