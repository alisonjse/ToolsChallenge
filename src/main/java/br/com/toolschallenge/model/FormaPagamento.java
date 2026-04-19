package br.com.toolschallenge.model;

import br.com.toolschallenge.model.enums.TipoPagamento;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FormaPagamento {
    private TipoPagamento tipo;
    private int parcelas;
}

