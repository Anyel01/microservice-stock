package com.pragma.serviceStock.adapters.driven.jpa.mysql.exception;

public class CategoriaAlreadyExistsException extends RuntimeException {
    public CategoriaAlreadyExistsException() {
        super("Categoria already exists");
    }
}
