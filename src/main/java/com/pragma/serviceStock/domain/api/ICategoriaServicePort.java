package com.pragma.serviceStock.domain.api;

import com.pragma.serviceStock.domain.model.Categoria;

import java.util.List;

public interface ICategoriaServicePort {
    void saveCategoria(Categoria categoria);

    Categoria getCategoria(String name);

    List<Categoria> getCategorias(Integer page, Integer size, boolean asc);

    List<Categoria> getAllCategorias(Integer page, Integer size);
}


