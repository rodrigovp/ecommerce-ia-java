package br.com.rodnet.clientes;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

public record Produto(

        @NotNull
        String time,

        @NotNull
        String nome,

        @NotNull
        String descricao,

        @NotNull @DecimalMin(value = "0.01")
        BigDecimal preco,

        @NotNull
        String categoria) {
}
