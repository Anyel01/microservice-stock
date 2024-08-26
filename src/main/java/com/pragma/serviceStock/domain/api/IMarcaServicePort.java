package com.pragma.serviceStock.domain.api;

import com.pragma.serviceStock.domain.model.Marca;

import java.util.List;

public interface IMarcaServicePort {
    void saveMarca(Marca marca);
    Marca getMarca(String name);
    List<Marca> getAllMarcas(Integer page, Integer size, String sortField, String sortOrder);
    void updateMarca(String name, Marca marca);
}
