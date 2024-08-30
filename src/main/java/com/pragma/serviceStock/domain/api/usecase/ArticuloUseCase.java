package com.pragma.serviceStock.domain.api.usecase;


import com.pragma.serviceStock.domain.api.IArticuloServicePort;
import com.pragma.serviceStock.domain.model.Articulo;
import com.pragma.serviceStock.domain.spi.IArticuloPersistencePort;

import java.util.List;
import java.util.Optional;

public class ArticuloUseCase implements IArticuloServicePort {

    private final IArticuloPersistencePort articuloPersistencePort;

    public ArticuloUseCase(IArticuloPersistencePort articuloPersistencePort) {
        this.articuloPersistencePort = articuloPersistencePort;
    }

    @Override
    public Articulo addArticulo(Articulo articulo) {
        return articuloPersistencePort.addArticulo(articulo);
    }

    @Override
    public Articulo updateArticulo(Articulo articulo) {
        return articuloPersistencePort.updateArticulo(articulo);
    }

    @Override
    public void deleteArticulo(Long id) {
        articuloPersistencePort.deleteArticulo(id);
    }

    @Override
    public List<Articulo> getAllArticulos() {
        return articuloPersistencePort.getAllArticulos();
    }

    @Override
    public Optional<Articulo> getArticuloById(Long id) {
        return articuloPersistencePort.getArticuloById(id);
    }


}
