package br.com.toolschallenge.repository;

import br.com.toolschallenge.model.Descricao;
import br.com.toolschallenge.model.FormaPagamento;
import br.com.toolschallenge.model.Transacao;
import br.com.toolschallenge.model.enums.StatusTransacao;
import br.com.toolschallenge.model.enums.TipoPagamento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoRepositoryTest {

    private PagamentoRepository repository;

    @BeforeEach
    void setUp() {
        repository = new PagamentoRepository();
    }

    private Transacao criarTransacao(String id) {
        Descricao descricao = new Descricao(
                BigDecimal.valueOf(100.0),
                LocalDateTime.of(2026, 4, 17, 17, 0, 0),
                "Loja Teste",
                "1234567890",
                "987654321",
                StatusTransacao.AUTORIZADO
        );

        FormaPagamento forma = new FormaPagamento(TipoPagamento.AVISTA, 1);

        return new Transacao(id, "4444123412341234", descricao, forma);
    }

    @Test
    void deveSalvarTransacao() {
        repository.salvar(criarTransacao("id-1"));

        assertTrue(repository.existePorId("id-1"));
    }

    @Test
    void deveBuscarTransacaoPorId() {
        repository.salvar(criarTransacao("id-1"));

        Transacao encontrada = repository.buscarPorId("id-1");
        assertNotNull(encontrada);
        assertEquals("id-1", encontrada.getId());
    }

    @Test
    void deveListarTodasTransacoes() {
        repository.salvar(criarTransacao("id-1"));
        repository.salvar(criarTransacao("id-2"));

        List<Transacao> lista = repository.listarTodos();
        assertEquals(2, lista.size());
    }

    @Test
    void deveAtualizarTransacao() {
        Transacao transacao = criarTransacao("id-1");
        repository.salvar(transacao);

        transacao.getDescricao().setStatus(StatusTransacao.CANCELADO);
        repository.atualizar(transacao);

        Transacao atualizada = repository.buscarPorId("id-1");
        assertEquals(StatusTransacao.CANCELADO, atualizada.getDescricao().getStatus());
    }
}

