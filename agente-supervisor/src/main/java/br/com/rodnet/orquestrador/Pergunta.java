package br.com.rodnet.orquestrador;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Pergunta(@JsonProperty String texto) {

    @Override
    public String toString(){
        return texto;
    }
}
