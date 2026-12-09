package com.br.toolschallenge.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record TransacaoWrapperDTO<T>(
        @NotNull(message = "O objeto 'transacao' é obrigatório")
        @Valid
        T transacao
) {
}
