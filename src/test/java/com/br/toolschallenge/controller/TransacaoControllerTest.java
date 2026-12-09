package com.br.toolschallenge.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransacaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Deve realizar o fluxo completo: pagar, consultar por ID e estornar seguindo o contrato JSON")
    void deveExecutarFluxoCompletoDeTransacao() throws Exception {
        String payloadPagamento = """
                {
                  "transacao": {
                    "cartao": "4444********1234",
                    "id": "100023568900099",
                    "descricao": {
                      "valor": "500.50",
                      "dataHora": "01/05/2021 18:30:00",
                      "estabelecimento": "PetShop Mundo cão"
                    },
                    "formaPagamento": {
                      "tipo": "AVISTA",
                      "parcelas": "1"
                    }
                  }
                }
                """;

        mockMvc.perform(post("/api/transacoes/pagamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payloadPagamento))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.transacao.id").value("100023568900099"))
                .andExpect(jsonPath("$.transacao.descricao.valor").value("500.50"))
                .andExpect(jsonPath("$.transacao.descricao.status").value("AUTORIZADO"))
                .andExpect(jsonPath("$.transacao.descricao.nsu").isNotEmpty())
                .andExpect(jsonPath("$.transacao.descricao.codigoAutorizacao").isNotEmpty())
                .andExpect(jsonPath("$.transacao.formaPagamento.tipo").value("AVISTA"))
                .andExpect(jsonPath("$.transacao.formaPagamento.parcelas").value("1"));

        mockMvc.perform(get("/api/transacoes/100023568900099"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.transacao.id").value("100023568900099"))
                .andExpect(jsonPath("$.transacao.descricao.status").value("AUTORIZADO"));

        mockMvc.perform(post("/api/transacoes/100023568900099/estornos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.transacao.id").value("100023568900099"))
                .andExpect(jsonPath("$.transacao.descricao.status").value("CANCELADO"));
    }

    @Test
    @DisplayName("Deve retornar 404 ao consultar transação inexistente")
    void deveRetornarNotFoundParaIdInexistente() throws Exception {
        mockMvc.perform(get("/api/transacoes/id-inexistente"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.erro").value("Recurso não encontrado"));
    }
}
