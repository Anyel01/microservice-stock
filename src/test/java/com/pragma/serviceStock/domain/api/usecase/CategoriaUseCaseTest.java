package com.pragma.serviceStock.domain.api.usecase;

import com.pragma.serviceStock.domain.model.Categoria;
import com.pragma.serviceStock.domain.spi.ICategoriaPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CategoriaUseCaseTest {

    @Mock
    private ICategoriaPersistencePort categoriaPersistencePort;

    private CategoriaUseCase categoriaUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        categoriaUseCase = new CategoriaUseCase(categoriaPersistencePort);
    }

    @Test
    void saveCategoriaTest() {
        Categoria categoria = new Categoria("1", "Categoria 1", "Description 1", Collections.emptyList());
        categoriaUseCase.saveCategoria(categoria);
        verify(categoriaPersistencePort, times(1)).saveCategoria(categoria);
    }
}
