package com.pragma.serviceStock.domain.spi;


import com.pragma.serviceStock.domain.model.Categoria;

import java.util.List;
public interface ICategoriaPersistencePort {
    void saveCategoria(Categoria categoria);
    Categoria getCategoria(String name);
    List<Categoria> getCategorias(Integer page, Integer size);

    List<Categoria> getAllCategorias(Integer page, Integer size);

    List<Categoria> getAllCategorias(Integer page, Integer size, boolean asc);
}
