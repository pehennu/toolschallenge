package com.br.toolschallenge.service.strategy;

import com.br.toolschallenge.domain.FormaPagamento;
import com.br.toolschallenge.domain.TipoPagamento;
import com.br.toolschallenge.exception.RegraNegocioException;
import org.springframework.stereotype.Component;

@Component
public class PagamentoAVistaStrategy implements ValidacaoPagamentoStrategy {

    @Override
    public boolean suporta(TipoPagamento tipo) {
        return tipo == TipoPagamento.AVISTA;
    }

    @Override
    public void validar(FormaPagamento formaPagamento) {
        if (formaPagamento.getParcelas() != 1) {
            throw new RegraNegocioException("Pagamentos à vista devem possuir exatamente 1 parcela.");
        }
    }
}
