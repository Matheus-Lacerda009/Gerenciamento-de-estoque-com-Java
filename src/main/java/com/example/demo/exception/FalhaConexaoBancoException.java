package com.example.demo.exception;

public class FalhaConexaoBancoException extends RuntimeException {
    public FalhaConexaoBancoException(String message) {
        super(message);
    }
}
