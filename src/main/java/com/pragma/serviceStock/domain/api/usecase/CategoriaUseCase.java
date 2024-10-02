package com.pragma.serviceStock.domain.api.usecase;

import com.pragma.serviceStock.domain.api.ICategoriaServicePort;
import com.pragma.serviceStock.domain.model.Categoria;
import com.pragma.serviceStock.domain.spi.ICategoriaPersistencePort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

public class CategoriaUseCase implements ICategoriaServicePort {
    private final ICategoriaPersistencePort categoriaPersistencePort;



    public CategoriaUseCase(ICategoriaPersistencePort categoriaPersistencePort) {
        this.categoriaPersistencePort = categoriaPersistencePort;
    }

    @Override
    public void saveCategoria(Categoria categoria) {
        categoriaPersistencePort.saveCategoria(categoria);
    }

    @Override
    public Categoria getCategoria(String name) {
        return categoriaPersistencePort.getCategoria(name);
    }

    @Override
    public List<Categoria> getAllCategorias(Integer page, Integer size) {
        return categoriaPersistencePort.getAllCategorias(page, size);
    }

    @Override
    public List<Categoria> getCategorias(Integer page, Integer size, boolean asc) {
        Pageable pageable = PageRequest.of(page, size, asc ? Sort.by("name").ascending() : Sort.by("name").descending());
        return categoriaPersistencePort.getCategorias(pageable);
    }
}
