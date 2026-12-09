package com.br.toolschallenge.dto;

import com.br.toolschallenge.domain.FormaPagamento;
import com.br.toolschallenge.domain.TipoPagamento;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record FormaPagamentoDTO(
        @NotNull(message = "O tipo da forma de pagamento é obrigatório")
        TipoPagamento tipo,

        @NotNull(message = "A quantidade de parcelas é obrigatória")
        @Min(value = 1, message = "A quantidade mínima de parcelas é 1")
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        Integer parcelas
) {
    public FormaPagamento toDomain() {
        return new FormaPagamento(tipo, parcelas);
    }

    public static FormaPagamentoDTO fromDomain(FormaPagamento domain) {
        return new FormaPagamentoDTO(domain.getTipo(), domain.getParcelas());
    }
}
