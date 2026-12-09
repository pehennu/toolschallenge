package com.br.toolschallenge.service;

import com.br.toolschallenge.domain.FormaPagamento;
import com.br.toolschallenge.domain.StatusTransacao;
import com.br.toolschallenge.domain.TipoPagamento;
import com.br.toolschallenge.domain.Transacao;
import com.br.toolschallenge.exception.RegraNegocioException;
import com.br.toolschallenge.exception.TransacaoDuplicadaException;
import com.br.toolschallenge.exception.TransacaoNaoEncontradaException;
import com.br.toolschallenge.repository.TransacaoEmMemoria;
import com.br.toolschallenge.service.strategy.PagamentoAVistaStrategy;
import com.br.toolschallenge.service.strategy.PagamentoParceladoStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoServiceTest {

    private PagamentoService pagamentoService;

    @BeforeEach
    void setUp() {
        TransacaoEmMemoria repository = new TransacaoEmMemoria();
        pagamentoService = new PagamentoService(
                repository,
                List.of(new PagamentoAVistaStrategy(), new PagamentoParceladoStrategy())
        );
    }

    @Test
    @DisplayName("Deve processar pagamento à vista com sucesso e gerar NSU e código de autorização")
    void deveProcessarPagamentoAVistaComSucesso() {
        Transacao transacao = pagamentoService.processarPagamento(
                "100023568900001",
                "4444********1234",
                new BigDecimal("500.50"),
                LocalDateTime.of(2021, 5, 1, 18, 30, 0),
                "PetShop Mundo cão",
                new FormaPagamento(TipoPagamento.AVISTA, 1)
        );

        assertNotNull(transacao);
        assertEquals("100023568900001", transacao.getId());
        assertEquals(StatusTransacao.AUTORIZADO, transacao.getDescricao().getStatus());
        assertNotNull(transacao.getDescricao().getNsu());
        assertEquals(10, transacao.getDescricao().getNsu().length());
        assertNotNull(transacao.getDescricao().getCodigoAutorizacao());
        assertEquals(9, transacao.getDescricao().getCodigoAutorizacao().length());
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar registrar transação com ID duplicado")
    void deveLancarExcecaoQuandoIdDuplicado() {
        FormaPagamento formaPagamento = new FormaPagamento(TipoPagamento.AVISTA, 1);

        pagamentoService.processarPagamento(
                "100023568900001",
                "4444********1234",
                new BigDecimal("100.00"),
                LocalDateTime.now(),
                "Loja Teste",
                formaPagamento
        );

        assertThrows(TransacaoDuplicadaException.class, () ->
                pagamentoService.processarPagamento(
                        "100023568900001",
                        "4444********1234",
                        new BigDecimal("200.00"),
                        LocalDateTime.now(),
                        "Loja Teste",
                        formaPagamento
                )
        );
    }

    @Test
    @DisplayName("Deve recusar pagamento à vista com mais de 1 parcela")
    void deveRecusarPagamentoAVistaComMaisDeUmaParcela() {
        assertThrows(RegraNegocioException.class, () ->
                pagamentoService.processarPagamento(
                        "100023568900002",
                        "4444********1234",
                        new BigDecimal("150.00"),
                        LocalDateTime.now(),
                        "Loja Teste",
                        new FormaPagamento(TipoPagamento.AVISTA, 3)
                )
        );
    }

    @Test
    @DisplayName("Deve recusar pagamento parcelado com apenas 1 parcela")
    void deveRecusarPagamentoParceladoComUmaParcela() {
        assertThrows(RegraNegocioException.class, () ->
                pagamentoService.processarPagamento(
                        "100023568900003",
                        "4444********1234",
                        new BigDecimal("150.00"),
                        LocalDateTime.now(),
                        "Loja Teste",
                        new FormaPagamento(TipoPagamento.PARCELADO_LOJA, 1)
                )
        );
    }

    @Test
    @DisplayName("Deve estornar transação autorizada alterando status para CANCELADO")
    void deveEstornarTransacaoComSucesso() {
        pagamentoService.processarPagamento(
                "100023568900004",
                "4444********1234",
                new BigDecimal("250.00"),
                LocalDateTime.now(),
                "Mercado Central",
                new FormaPagamento(TipoPagamento.PARCELADO_EMISSOR, 2)
        );

        Transacao estornada = pagamentoService.estornar("100023568900004");

        assertEquals(StatusTransacao.CANCELADO, estornada.getDescricao().getStatus());
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar estornar transação já cancelada")
    void deveLancarExcecaoAoEstornarTransacaoJaCancelada() {
        pagamentoService.processarPagamento(
                "100023568900005",
                "4444********1234",
                new BigDecimal("250.00"),
                LocalDateTime.now(),
                "Mercado Central",
                new FormaPagamento(TipoPagamento.AVISTA, 1)
        );

        pagamentoService.estornar("100023568900005");

        assertThrows(RegraNegocioException.class, () ->
                pagamentoService.estornar("100023568900005")
        );
    }

    @Test
    @DisplayName("Deve lançar exceção ao consultar transação inexistente")
    void deveLancarExcecaoQuandoTransacaoNaoEncontrada() {
        assertThrows(TransacaoNaoEncontradaException.class, () ->
                pagamentoService.buscarPorId("999999999")
        );
    }
}
