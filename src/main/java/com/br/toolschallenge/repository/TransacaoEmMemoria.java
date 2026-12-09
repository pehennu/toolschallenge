package com.br.toolschallenge.repository;

import com.br.toolschallenge.domain.Transacao;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TransacaoEmMemoria implements TransacaoRepository {

    private final Map<String, Transacao> bancoEmMemoria = new ConcurrentHashMap<>();

    @Override
    public Transacao salvar(Transacao transacao) {
        bancoEmMemoria.put(transacao.getId(), transacao);
        return transacao;
    }

    @Override
    public Optional<Transacao> buscarPorId(String id) {
        return Optional.ofNullable(bancoEmMemoria.get(id));
    }

    @Override
    public List<Transacao> buscarTodas() {
        return new ArrayList<>(bancoEmMemoria.values());
    }

    @Override
    public boolean existePorId(String id) {
        return bancoEmMemoria.containsKey(id);
    }
}
