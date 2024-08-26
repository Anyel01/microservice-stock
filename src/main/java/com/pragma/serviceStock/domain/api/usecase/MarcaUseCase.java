package com.pragma.serviceStock.domain.api.usecase;

import com.pragma.serviceStock.domain.model.Marca;
import com.pragma.serviceStock.domain.spi.IMarcaPersistencePort;
import com.pragma.serviceStock.domain.api.IMarcaServicePort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class MarcaUseCase implements IMarcaServicePort {
    private final IMarcaPersistencePort marcaPersistencePort;

    @Override
    public void saveMarca(Marca marca) {
        marcaPersistencePort.saveMarca(marca);
    }

    @Override
    public Marca getMarca(String name) {
        return marcaPersistencePort.getMarca(name);
    }

    @Override
    public List<Marca> getAllMarcas(Integer page, Integer size, String sortField, String sortOrder) {
        return marcaPersistencePort.getAllMarcas(page, size, sortField, sortOrder);
    }

    @Override
    public void updateMarca(String name, Marca marca) {
        Marca existingMarca = marcaPersistencePort.getMarca(name);
        existingMarca.setDescription(marca.getDescription());
        marcaPersistencePort.saveMarca(existingMarca);
    }
}
