package com.pragma.serviceStock.adapters.driven.jpa.mysql.exception;

public class MarcaAlreadyExistsException extends RuntimeException {

    public MarcaAlreadyExistsException() {
        super("Marca already exists.");
    }

}
