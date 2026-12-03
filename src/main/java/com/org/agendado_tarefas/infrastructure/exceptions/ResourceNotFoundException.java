package com.org.agendado_tarefas.infrastructure.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String mesnagem) {

        super(mesnagem);
    }

    public ResourceNotFoundException(String mensagem, Throwable throwable) {
super(mensagem, throwable);
    }
}
