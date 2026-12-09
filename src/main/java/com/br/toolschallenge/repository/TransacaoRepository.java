package com.br.toolschallenge.repository;

import com.br.toolschallenge.domain.Transacao;

import java.util.List;
import java.util.Optional;

public interface TransacaoRepository {
    Transacao salvar(Transacao transacao);

    Optional<Transacao> buscarPorId(String id);

    List<Transacao> buscarTodas();

    boolean existePorId(String id);
}