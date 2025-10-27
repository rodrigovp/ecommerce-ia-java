package br.com.rodnet.clientes;

import jakarta.validation.constraints.Email;

import javax.validation.constraints.NotNull;

public record Cliente(
        @NotNull
        String nome,

        @Email
        String email
) {
}
