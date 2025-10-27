package br.com.rodnet.vendas;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

public record ItemPedido(

        @NotNull
        Produto produto,

        @Min(1)
        int quantidade
) {

    public BigDecimal valor() {
        return produto.preco().multiply(BigDecimal.valueOf(quantidade));
    }
}
