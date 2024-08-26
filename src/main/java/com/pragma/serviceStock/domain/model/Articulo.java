package com.pragma.serviceStock.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Collection;


@Setter
@Getter
public class Articulo {

    private String id;
    private String name;
    private String description;

    public Articulo(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }



}
