package com.br.toolschallenge.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

public record ErroResponseDTO(
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
        LocalDateTime timestamp,
        int status,
        String erro,
        List<String> detalhes
) {
    public ErroResponseDTO(int status, String erro, List<String> detalhes) {
        this(LocalDateTime.now(), status, erro, detalhes);
    }
}
