package com.pragma.serviceStock.adapters.driven.jpa.mysql.exception;

public class ArticuloAlreadyExistsException extends RuntimeException {

    public ArticuloAlreadyExistsException() {
        super("Articulo already exists.");
    }

}
