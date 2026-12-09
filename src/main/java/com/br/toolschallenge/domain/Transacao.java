package com.br.toolschallenge.domain;

import com.br.toolschallenge.exception.RegraNegocioException;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Transacao {

    private final String id;
    private final String cartao;
    private final Descricao descricao;
    private final FormaPagamento formaPagamento;

    public Transacao(String id, String cartao, Descricao descricao, FormaPagamento formaPagamento) {
        this.id = Objects.requireNonNull(id, "ID da transação é obrigatório");
        this.cartao = Objects.requireNonNull(cartao, "Cartão é obrigatório");
        this.descricao = Objects.requireNonNull(descricao, "Descrição é obrigatória");
        this.formaPagamento = Objects.requireNonNull(formaPagamento, "Forma de pagamento é obrigatória");
    }

    public void estornar() {
        if (this.descricao.getStatus() == StatusTransacao.CANCELADO) {
            throw new RegraNegocioException("Transação já se encontra cancelada.");
        }
        if (this.descricao.getStatus() == StatusTransacao.NEGADO) {
            throw new RegraNegocioException("Não é possível estornar uma transação negada.");
        }
        this.descricao.atualizarStatus(StatusTransacao.CANCELADO);
    }
}
