package com.br.toolschallenge.service;

import com.br.toolschallenge.domain.Descricao;
import com.br.toolschallenge.domain.FormaPagamento;
import com.br.toolschallenge.domain.StatusTransacao;
import com.br.toolschallenge.domain.Transacao;
import com.br.toolschallenge.exception.RegraNegocioException;
import com.br.toolschallenge.exception.TransacaoDuplicadaException;
import com.br.toolschallenge.exception.TransacaoNaoEncontradaException;
import com.br.toolschallenge.repository.TransacaoRepository;
import com.br.toolschallenge.service.strategy.ValidacaoPagamentoStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PagamentoService {

    private final TransacaoRepository transacaoRepository;
    private final List<ValidacaoPagamentoStrategy> strategies;

    public PagamentoService(TransacaoRepository transacaoRepository,
                            List<ValidacaoPagamentoStrategy> strategies) {
        this.transacaoRepository = transacaoRepository;
        this.strategies = strategies;
    }

    public Transacao processarPagamento(String id,
                                        String cartao,
                                        BigDecimal valor,
                                        LocalDateTime dataHora,
                                        String estabelecimento,
                                        FormaPagamento formaPagamento) {
        if (transacaoRepository.existePorId(id)) {
            throw new TransacaoDuplicadaException(id);
        }

        validarFormaPagamento(formaPagamento);

        StatusTransacao status = definirStatusAutorizacao(valor);
        String nsu = gerarNumeroAleatorio(10);
        String codigoAutorizacao = status == StatusTransacao.AUTORIZADO ? gerarNumeroAleatorio(9) : null;

        Descricao descricao = new Descricao(
                valor,
                dataHora,
                estabelecimento,
                nsu,
                codigoAutorizacao,
                status
        );

        Transacao transacao = new Transacao(id, cartao, descricao, formaPagamento);
        return transacaoRepository.salvar(transacao);
    }

    public Transacao estornar(String id) {
        Transacao transacao = buscarPorId(id);
        transacao.estornar();
        return transacaoRepository.salvar(transacao);
    }

    public Transacao buscarPorId(String id) {
        return transacaoRepository.buscarPorId(id)
                .orElseThrow(() -> new TransacaoNaoEncontradaException(id));
    }

    public List<Transacao> listarTodas() {
        return transacaoRepository.buscarTodas();
    }

    private void validarFormaPagamento(FormaPagamento formaPagamento) {
        ValidacaoPagamentoStrategy strategy = strategies.stream()
                .filter(s -> s.suporta(formaPagamento.getTipo()))
                .findFirst()
                .orElseThrow(() -> new RegraNegocioException(
                        "Nenhuma regra encontrada para o tipo: " + formaPagamento.getTipo()
                ));

        strategy.validar(formaPagamento);
    }

    private StatusTransacao definirStatusAutorizacao(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            return StatusTransacao.NEGADO;
        }
        return StatusTransacao.AUTORIZADO;
    }

    private String gerarNumeroAleatorio(int digitos) {
        long min = (long) Math.pow(10, digitos - 1);
        long max = (long) Math.pow(10, digitos) - 1;
        return String.valueOf(ThreadLocalRandom.current().nextLong(min, max + 1));
    }
}
