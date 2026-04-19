package br.com.toolschallenge.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Transacao {
    private String id;
    private String cartao;
    private Descricao descricao;
    private FormaPagamento formaPagamento;
}
