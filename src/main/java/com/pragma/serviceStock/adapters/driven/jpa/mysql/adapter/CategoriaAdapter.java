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
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@RequiredArgsConstructor
public class CategoriaAdapter implements ICategoriaPersistencePort {
    private final ICategoriaRepository categoriaRepository;
    private final ICategoriaEntityMapper categoriaEntityMapper;

    @Override
    public void saveCategoria(Categoria categoria) {
        // Validación de nombre único
        if (categoriaRepository.findByName(categoria.getName()).isPresent()) {
            throw new CategoriaAlreadyExistsException();
        }

        // Validación de longitud de nombre y descripción
        if (categoria.getName().length() > 50) {
            throw new IllegalArgumentException("El nombre de la categoría no puede superar los 50 caracteres.");
        }

        if (categoria.getDescription().length() > 90) {
            throw new IllegalArgumentException("La descripción de la categoría no puede superar los 90 caracteres.");
        }

        // Validación de descripción obligatoria
        if (categoria.getDescription() == null || categoria.getDescription().isEmpty()) {
            throw new IllegalArgumentException("La descripción de la categoría es obligatoria.");
        }

        // Guardar la categoría
        categoriaRepository.save(categoriaEntityMapper.toEntity(categoria));
    }

    @Override
    public Categoria getCategoria(String name) {
        CategoriaEntity categoria = categoriaRepository.findByNameContaining(name)
                .orElseThrow(() -> new ElementNotFoundException("Categoría no encontrada con el nombre: " + name));
        return categoriaEntityMapper.toModel(categoria);
    }

    @Override
    public List<Categoria> getCategorias(Integer page, Integer size) {
        Pageable pagination = PageRequest.of(page, size);
        List<CategoriaEntity> categorias = categoriaRepository.findAll(pagination).getContent();
        if (categorias.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categoriaEntityMapper.toModelList(categorias);
    }

    @Override
    public List<Categoria> getAllCategorias(Integer page, Integer size) {
        return getCategorias(page, size);
    }

    @Override
    public List<Categoria> getAllCategorias(Integer page, Integer size, boolean asc) {
        Pageable pagination = PageRequest.of(page, size, asc ? Sort.by("name").ascending() : Sort.by("name").descending());
        List<CategoriaEntity> categorias = categoriaRepository.findAll(pagination).getContent();
        if (categorias.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categoriaEntityMapper.toModelList(categorias);
    }
}
