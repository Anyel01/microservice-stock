package com.pragma.serviceStock.adapters.driven.jpa.mysql.adapter;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.CategoriaEntity;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.exception.CategoriaAlreadyExistsException;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.exception.NoDataFoundException;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper.ICategoriaEntityMapper;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.repository.ICategoriaRepository;
import com.pragma.serviceStock.domain.model.Categoria;
import com.pragma.serviceStock.domain.spi.ICategoriaPersistencePort;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CategoriaAdapter implements ICategoriaPersistencePort {
    private final ICategoriaRepository categoriaRepository;
    private final ICategoriaEntityMapper categoriaEntityMapper;

    @Override
    public boolean existsById(Long id) {
        return categoriaRepository.existsById(id);
    }


    @Override
    public void saveCategoria(Categoria categoria) {
        validateCategoria(categoria);
        CategoriaEntity categoriaEntity = categoriaEntityMapper.toEntity(categoria);
        categoriaRepository.save(categoriaEntity);
    }

    private void validateCategoria(Categoria categoria) {
        if (categoriaRepository.findByName(categoria.getName()).isPresent()) {
            throw new CategoriaAlreadyExistsException();
        }
        if (categoria.getName().length() > 50 || categoria.getDescription().length() > 90) {
            throw new IllegalArgumentException("Longitud de nombre o descripción excedida.");
        }
        if (categoria.getDescription() == null || categoria.getDescription().isEmpty()) {
            throw new IllegalArgumentException("La descripción de la categoría es obligatoria.");
        }
    }

}



