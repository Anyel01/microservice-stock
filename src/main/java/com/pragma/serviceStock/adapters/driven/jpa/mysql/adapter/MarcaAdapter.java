package com.pragma.serviceStock.adapters.driven.jpa.mysql.adapter;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.MarcaEntity;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.exception.MarcaAlreadyExistsException;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.exception.ElementNotFoundException;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.exception.NoDataFoundException;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper.IMarcaEntityMapper;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.repository.IMarcaRepository;
import com.pragma.serviceStock.domain.model.Marca;
import com.pragma.serviceStock.domain.spi.IMarcaPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@RequiredArgsConstructor
public class MarcaAdapter implements IMarcaPersistencePort {
    private final IMarcaRepository marcaRepository;
    private final IMarcaEntityMapper marcaEntityMapper;

    @Override
    public void saveMarca(Marca marca) {
        if (marcaRepository.findByName(marca.getName()).isPresent()) {
            throw new MarcaAlreadyExistsException();
        }

        marcaRepository.save(marcaEntityMapper.toEntity(marca));
    }

    @Override
    public Marca getMarca(String name) {
        MarcaEntity marca = marcaRepository.findByName(name)
                .orElseThrow(ElementNotFoundException::new);
        return marcaEntityMapper.toModel(marca);
    }

    @Override
    public List<Marca> getAllMarcas(Integer page, Integer size, String sortField, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        Pageable pagination = PageRequest.of(page, size, sort);
        List<MarcaEntity> marcas = marcaRepository.findAll(pagination).getContent();
        if (marcas.isEmpty()) {
            throw new NoDataFoundException();
        }
        return marcaEntityMapper.toModelList(marcas);
    }
}
