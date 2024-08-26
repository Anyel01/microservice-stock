package com.pragma.serviceStock.adapters.driven.jpa.mysql.exception;

public class InvalidCategoriaCountException extends RuntimeException {

    public InvalidCategoriaCountException() {
        super("El artículo debe tener entre 1 y 3 categorías asociadas.");

    }

}
