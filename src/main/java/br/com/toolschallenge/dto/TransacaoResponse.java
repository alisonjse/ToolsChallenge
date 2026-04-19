package br.com.toolschallenge.dto;

import br.com.toolschallenge.model.Descricao;
import br.com.toolschallenge.model.FormaPagamento;
import br.com.toolschallenge.model.Transacao;
import br.com.toolschallenge.utils.CardUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TransacaoResponse {
    private String id;
    private String cartao;
    private Descricao descricao;
    private FormaPagamento formaPagamento;

    public static TransacaoResponse from(Transacao transacao) {
        return new TransacaoResponse(
                transacao.getId(),
                CardUtils.maskCard(transacao.getCartao()),
                transacao.getDescricao(),
                transacao.getFormaPagamento()
        );
    }
}

