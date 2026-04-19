package br.com.toolschallenge.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransacaoRequest {
    @NotBlank
    private String id;

    @NotBlank(message = "O número do cartão não pode estar em branco")
    @Size(min = 16, max = 16, message = "O número do cartão deve ter exatamente 16 dígitos")
    private String cartao;

    @Valid
    @NotNull
    private DescricaoRequest descricao;

    @Valid
    @NotNull
    private FormaPagamentoRequest formaPagamento;
}
