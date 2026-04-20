package br.com.toolschallenge.service;

import br.com.toolschallenge.dto.DescricaoRequest;
import br.com.toolschallenge.dto.FormaPagamentoRequest;
import br.com.toolschallenge.dto.TransacaoRequest;
import br.com.toolschallenge.dto.TransacaoResponse;
import br.com.toolschallenge.exception.TransacaoDuplicadaException;
import br.com.toolschallenge.exception.TransacaoNaoEncontradaException;
import br.com.toolschallenge.model.enums.StatusTransacao;
import br.com.toolschallenge.model.enums.TipoPagamento;
import br.com.toolschallenge.repository.PagamentoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoServiceTest {

    private PagamentoService service;

    @BeforeEach
    void setUp() {
        PagamentoRepository repository = new PagamentoRepository();
        service = new PagamentoService(repository);
    }

    private TransacaoRequest criarRequest(String id) {
        DescricaoRequest descricao = new DescricaoRequest();
        descricao.setValor(BigDecimal.valueOf(100.0));
        descricao.setDataHora(LocalDateTime.of(2026, 4, 17, 17, 0, 0));
        descricao.setEstabelecimento("Loja Teste");

        FormaPagamentoRequest forma = new FormaPagamentoRequest();
        forma.setTipo(TipoPagamento.valueOf("AVISTA"));
        forma.setParcelas(1);

        TransacaoRequest request = new TransacaoRequest();
        request.setId(id);
        request.setCartao("4444123412341234");
        request.setDescricao(descricao);
        request.setFormaPagamento(forma);

        return request;
    }

    @Test
    void deveProcessarPagamentoComSucesso() {
        TransacaoRequest request = criarRequest("id-123");
        TransacaoResponse response = service.processarPagamento(request);

        assertEquals("id-123", response.getId());
        assertEquals("4444********1234", response.getCartao());
        assertEquals(StatusTransacao.AUTORIZADO, response.getDescricao().getStatus());
        assertNotNull(response.getDescricao().getNsu());
        assertNotNull(response.getDescricao().getCodigoAutorizacao());
    }

    @Test
    void deveLancarExcecaoQuandoIdDuplicado() {
        TransacaoRequest request = criarRequest("id-123");
        service.processarPagamento(request);

        TransacaoRequest duplicado = criarRequest("id-123");
        assertThrows(TransacaoDuplicadaException.class,
                () -> service.processarPagamento(duplicado));
    }

    @Test
    void deveEstornarTransacaoExistente() {
        TransacaoRequest request = criarRequest("id-123");
        service.processarPagamento(request);

        TransacaoResponse estornado = service.estornarTransacao("id-123");
        assertEquals(StatusTransacao.CANCELADO, estornado.getDescricao().getStatus());
    }

    @Test
    void deveLancarExcecaoAoEstornarTransacaoInexistente() {
        assertThrows(TransacaoNaoEncontradaException.class,
                () -> service.estornarTransacao("id-invalido"));
    }

    @Test
    void deveConsultarTransacaoPorId() {
        TransacaoRequest request = criarRequest("id-123");
        service.processarPagamento(request);

        TransacaoResponse consultada = service.consultarPorId("id-123");
        assertEquals("id-123", consultada.getId());
    }

    @Test
    void deveLancarExcecaoAoConsultarTransacaoInexistente() {
        assertThrows(TransacaoNaoEncontradaException.class,
                () -> service.consultarPorId("id-invalido"));
    }

    @Test
    void deveListarTransacoes() {
        service.processarPagamento(criarRequest("id-1"));
        service.processarPagamento(criarRequest("id-2"));

        List<TransacaoResponse> lista = service.listarTransacoes();

        assertEquals(2, lista.size());
        assertTrue(lista.stream().anyMatch(t -> t.getId().equals("id-1")));
        assertTrue(lista.stream().anyMatch(t -> t.getId().equals("id-2")));
    }
}


