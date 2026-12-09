package com.br.toolschallenge.exception;

public class TransacaoDuplicadaException extends RuntimeException {
    public TransacaoDuplicadaException(String id) {
        super("Já existe uma transação registrada com o ID: " + id);
    }
}
