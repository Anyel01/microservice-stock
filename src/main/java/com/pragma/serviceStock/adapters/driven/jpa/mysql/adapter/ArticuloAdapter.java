package com.pragma.serviceStock.adapters.driven.jpa.mysql.adapter;


import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.ArticuloEntity;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper.IArticuloEntityMapper;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.repository.IArticuloRepository;
import com.pragma.serviceStock.domain.model.Articulo;
import com.pragma.serviceStock.domain.spi.IArticuloPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ArticuloAdapter implements IArticuloPersistencePort {

    private final IArticuloRepository articuloRepository;
    private final IArticuloEntityMapper articuloEntityMapper;

    public ArticuloAdapter(IArticuloRepository articuloRepository, IArticuloEntityMapper articuloEntityMapper) {
        this.articuloRepository = articuloRepository;
        this.articuloEntityMapper = articuloEntityMapper;
    }

    @Override
    public Articulo addArticulo(Articulo articulo) {
        ArticuloEntity entity = articuloEntityMapper.toEntity(articulo);
        ArticuloEntity savedEntity = articuloRepository.save(entity);
        return articuloEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Articulo updateArticulo(Articulo articulo) {
        ArticuloEntity entity = articuloEntityMapper.toEntity(articulo);
        ArticuloEntity updatedEntity = articuloRepository.save(entity);
        return articuloEntityMapper.toDomain(updatedEntity);
    }

    @Override
    public void deleteArticulo(Long id) {
        articuloRepository.deleteById(id);
    }

    @Override
    public List<Articulo> getAllArticulos() {
        return articuloRepository.findAll()
                .stream()
                .map(articuloEntityMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Articulo> getArticulosByCategoriaId(Long categoriaId) {
        return List.of();
    }

    @Override
    public List<Articulo> getArticulosByMarcaId(Long marcaId) {
        return List.of();
    }

    @Override
    public void deleteArticuloById(Long id) {

    }

    @Override
    public List<Articulo> getArticulosOrderedBy(String orderBy, String direction) {
        return List.of();
    }

    @Override
    public Articulo saveArticulo(Articulo articulo) {
        return null;
    }

    @Override
    public Optional<Articulo> getArticuloById(Long id) {
        return Optional.ofNullable(articuloRepository.findById(id)
                .map(articuloEntityMapper::toDomain)
                .orElse(null));
    }
}
