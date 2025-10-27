package br.com.rodnet.vendas;

import jakarta.validation.constraints.NotEmpty;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

public record Pedido(
        @NotNull
        Cliente cliente,

        @NotNull
        @NotEmpty
        List<ItemPedido> itensPedido) {

    public BigDecimal valor(){
        return itensPedido.stream()
                .map(ItemPedido::valor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
