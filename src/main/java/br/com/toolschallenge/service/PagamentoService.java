package br.com.toolschallenge.service;

import br.com.toolschallenge.dto.TransacaoRequest;
import br.com.toolschallenge.dto.TransacaoResponse;
import br.com.toolschallenge.exception.TransacaoDuplicadaException;
import br.com.toolschallenge.exception.TransacaoNaoEncontradaException;
import br.com.toolschallenge.model.Descricao;
import br.com.toolschallenge.model.FormaPagamento;
import br.com.toolschallenge.model.Transacao;
import br.com.toolschallenge.model.enums.StatusTransacao;
import br.com.toolschallenge.repository.PagamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class PagamentoService {

    private final PagamentoRepository repository;

    public PagamentoService(PagamentoRepository repository) {
        this.repository = repository;
    }

    public TransacaoResponse processarPagamento(TransacaoRequest request) {
        validarDuplicidade(request.getId());

        Transacao transacao = criarTransacao(request);
        repository.salvar(transacao);

        return TransacaoResponse.from(transacao);
    }

    public TransacaoResponse estornarTransacao(String id) {
        Transacao transacao = repository.buscarPorId(id);
        if (transacao == null) {
            throw new TransacaoNaoEncontradaException(id);
        }
        transacao.getDescricao().setStatus(StatusTransacao.CANCELADO);
        repository.atualizar(transacao);
        return TransacaoResponse.from(transacao);
    }

    public List<TransacaoResponse> listarTransacoes() {
        return repository.listarTodos().stream()
                .map(TransacaoResponse::from)
                .toList();
    }

    public TransacaoResponse consultarPorId(String id) {
        Transacao transacao = repository.buscarPorId(id);
        if (transacao == null) {
            throw new TransacaoNaoEncontradaException(id);
        }
        return TransacaoResponse.from(transacao);
    }

    private void validarDuplicidade(String id) {
        if (repository.existePorId(id)) {
            throw new TransacaoDuplicadaException(id);
        }
    }

    private Transacao criarTransacao(TransacaoRequest request) {
        Descricao descricao = new Descricao(
                request.getDescricao().getValor(),
                request.getDescricao().getDataHora(),
                request.getDescricao().getEstabelecimento(),
                gerarNsu(),
                gerarCodigoAutorizacao(),
                StatusTransacao.AUTORIZADO
        );

        FormaPagamento formaPagamento = new FormaPagamento(
                request.getFormaPagamento().getTipo(),
                request.getFormaPagamento().getParcelas()
        );

        return new Transacao(
                request.getId(),
                request.getCartao(),
                descricao,
                formaPagamento
        );
    }

    private String gerarNsu() {
        return String.valueOf(ThreadLocalRandom.current()
                .nextLong(1000000000L, 9999999999L));
    }

    private String gerarCodigoAutorizacao() {
        return String.valueOf(ThreadLocalRandom.current()
                .nextLong(100000000L, 999999999L));
    }
}

