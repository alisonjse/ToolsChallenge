package br.com.toolschallenge.dto;

import br.com.toolschallenge.model.enums.TipoPagamento;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormaPagamentoRequest {
    @NotNull
    private TipoPagamento tipo;

    @Min(1)
    private int parcelas;
}
