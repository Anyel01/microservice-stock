package com.pragma.serviceStock.domain.spi;
import com.pragma.serviceStock.domain.model.Categoria;

public interface ICategoriaPersistencePort {
    boolean existsById(Long id);

    void saveCategoria(Categoria categoria);

}
