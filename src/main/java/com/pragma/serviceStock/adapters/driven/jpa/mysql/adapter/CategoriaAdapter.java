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

    @Override
    public Categoria getCategoria(String name) {
        CategoriaEntity categoriaEntity = categoriaRepository.findByName(name)
                .orElseThrow(() -> new ElementNotFoundException("Categoría no encontrada con el nombre: " + name));
        return categoriaEntityMapper.toModel(categoriaEntity);
    }

    @Override
    public List<Categoria> getAllCategorias(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        List<CategoriaEntity> categorias = categoriaRepository.findAll(pageable).getContent();
        if (categorias.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categoriaEntityMapper.toModelList(categorias);
    }

    @Override
    public List<Categoria> getCategorias(Pageable pageable) {
        List<CategoriaEntity> categorias = categoriaRepository.findAll(pageable).getContent();
        if (categorias.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categoriaEntityMapper.toModelList(categorias);
    }

    @Override
    public List<Categoria> getCategorias(Integer page, Integer size, boolean asc) {
        Pageable pagination = PageRequest.of(page, size, asc ? Sort.by("name").ascending() : Sort.by("name").descending());
        List<CategoriaEntity> categorias = categoriaRepository.findAll(pagination).getContent();
        if (categorias.isEmpty()) {
            throw new NoDataFoundException();
        }
        return categoriaEntityMapper.toModelList(categorias);
    }
}