package br.com.toolschallenge.repository;

import br.com.toolschallenge.model.Transacao;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PagamentoRepository {

    private final Map<String, Transacao> transacoes = new ConcurrentHashMap<>();

    public Transacao salvar(Transacao transacao) {
        transacoes.put(transacao.getId(), transacao);
        return transacao;
    }

    public Transacao buscarPorId(String id) {
        return transacoes.get(id);
    }

    public boolean existePorId(String id) {
        return transacoes.containsKey(id);
    }

    public List<Transacao> listarTodos() {
        return transacoes.values().stream().toList();
    }

    public void atualizar(Transacao transacao) {
        transacoes.put(transacao.getId(), transacao);
    }
}

