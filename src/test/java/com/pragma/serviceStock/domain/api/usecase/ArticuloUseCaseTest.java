package com.pragma.serviceStock.domain.api.usecase;

import com.pragma.serviceStock.domain.model.Articulo;
import com.pragma.serviceStock.domain.spi.IArticuloPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class ArticuloUseCaseTest {

    @Mock
    private IArticuloPersistencePort articuloPersistencePort;

    @InjectMocks
    private ArticuloUseCase articuloUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addArticuloTest() {
        Articulo articulo = new Articulo(1L, "Articulo 1", "Description 1", 10, 100.0);
        when(articuloPersistencePort.addArticulo(articulo)).thenReturn(articulo);

        Articulo result = articuloUseCase.addArticulo(articulo);

        assertEquals(articulo, result);
        verify(articuloPersistencePort, times(1)).addArticulo(articulo);
    }

    @Test
    void updateArticuloTest() {
        Articulo articulo = new Articulo(1L, "Articulo 1", "Description 1", 10, 100.0);
        when(articuloPersistencePort.updateArticulo(articulo)).thenReturn(articulo);

        Articulo result = articuloUseCase.updateArticulo(articulo);

        assertEquals(articulo, result);
        verify(articuloPersistencePort, times(1)).updateArticulo(articulo);
    }

    @Test
    void deleteArticuloTest() {
        Long articuloId = 1L;
        doNothing().when(articuloPersistencePort).deleteArticulo(articuloId);

        articuloUseCase.deleteArticulo(articuloId);

        verify(articuloPersistencePort, times(1)).deleteArticulo(articuloId);
    }

    @Test
    void getAllArticulosTest() {
        List<Articulo> expectedArticulos = Arrays.asList(
                new Articulo(1L, "Articulo 1", "Description 1", 10, 100.0),
                new Articulo(2L, "Articulo 2", "Description 2", 5, 50.0)
        );
        when(articuloPersistencePort.getAllArticulos()).thenReturn(expectedArticulos);

        List<Articulo> actualArticulos = articuloUseCase.getAllArticulos();

        assertEquals(expectedArticulos, actualArticulos);
    }

    @Test
    void getArticuloByIdTest() {
        Long articuloId = 1L;
        Articulo expectedArticulo = new Articulo(articuloId, "Articulo 1", "Description 1", 10, 100.0);
        when(articuloPersistencePort.getArticuloById(articuloId)).thenReturn(Optional.of(expectedArticulo));

        Optional<Articulo> actualArticulo = articuloUseCase.getArticuloById(articuloId);

        assertTrue(actualArticulo.isPresent());
        assertEquals(expectedArticulo, actualArticulo.get());
    }
}
