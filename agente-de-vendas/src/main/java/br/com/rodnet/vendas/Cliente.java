package br.com.rodnet.vendas;

import jakarta.validation.constraints.Email;

import javax.validation.constraints.NotNull;

public record Cliente(
        @NotNull
        String nome,

        @Email
        String email
) {
}
