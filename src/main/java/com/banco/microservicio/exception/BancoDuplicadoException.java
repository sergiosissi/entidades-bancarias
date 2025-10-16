package com.banco.microservicio.exception;

// HTTP 409 Conflict
public class BancoDuplicadoException extends RuntimeException {
    public BancoDuplicadoException(String message) {
        super(message);
    }
}