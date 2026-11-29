package br.com.games.dto;


import org.springframework.validation.FieldError;

public record AtributosValidos(String campo, String mensagem) {
    public AtributosValidos(FieldError erros){
        this(erros.getField(),erros.getDefaultMessage());
    }
}
