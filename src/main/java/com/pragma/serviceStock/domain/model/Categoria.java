package com.pragma.serviceStock.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class Categoria {

    private String id;
    private String name;
    private String description;

    public Categoria(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Categoria(String number, String name, String description, List<Object> objects) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
}
