package com.pragma.serviceStock.domain.api;


import com.pragma.serviceStock.domain.model.Articulo;

import java.util.List;
import java.util.Optional;

public interface IArticuloServicePort {
    Articulo addArticulo(Articulo articulo);

    Articulo updateArticulo(Articulo articulo);

    void deleteArticulo(Long id);

    List<Articulo> getAllArticulos();

    Optional<Articulo> getArticuloById(Long id);
}
