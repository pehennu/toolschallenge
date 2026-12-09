package com.br.toolschallenge.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PagamentoRequestDTO(
        @NotBlank(message = "O número do cartão é obrigatório")
        String cartao,

        @NotBlank(message = "O ID da transação é obrigatório")
        String id,

        @NotNull(message = "A descrição da transação é obrigatória")
        @Valid
        DescricaoRequestDTO descricao,

        @NotNull(message = "A forma de pagamento é obrigatória")
        @Valid
        FormaPagamentoDTO formaPagamento
) {
}
