package com.guilhermemoreno.gestao_vagas.exceptions;

public class UserAlreadyExists extends RuntimeException {
    public UserAlreadyExists(String message) {
        super("Usuário ou email já cadastrado");
    }
}
