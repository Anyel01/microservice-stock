package com.pragma.serviceStock.domain.spi;
import com.pragma.serviceStock.domain.model.Categoria;
import java.util.List;
import org.springframework.data.domain.Pageable;

public interface ICategoriaPersistencePort {
    boolean existsById(Long id);

    void saveCategoria(Categoria categoria);
    Categoria getCategoria(String name);

    List<Categoria> getAllCategorias(Integer page, Integer size);

    List<Categoria> getCategorias(Pageable pageable);

    List<Categoria> getCategorias(Integer page, Integer size, boolean asc);
}
