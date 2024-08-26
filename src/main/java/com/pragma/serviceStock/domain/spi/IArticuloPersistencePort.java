package com.pragma.serviceStock.domain.spi;
;
import com.pragma.serviceStock.domain.model.Articulo;

import java.util.List;
import java.util.Optional;

public interface IArticuloPersistencePort {
    Articulo saveArticulo(Articulo articulo);
    Optional<Articulo> getArticuloById(Long id);

    Articulo addArticulo(Articulo articulo);

    Articulo updateArticulo(Articulo articulo);

    void deleteArticulo(Long id);

    List<Articulo> getAllArticulos();
    List<Articulo> getArticulosByCategoriaId(Long categoriaId);
    List<Articulo> getArticulosByMarcaId(Long marcaId);
    void deleteArticuloById(Long id);
    List<Articulo> getArticulosOrderedBy(String orderBy, String direction); // Para la funcionalidad de ordenar
}
