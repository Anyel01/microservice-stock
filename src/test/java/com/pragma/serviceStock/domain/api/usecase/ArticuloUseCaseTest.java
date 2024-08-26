package com.pragma.serviceStock.domain.api.usecase;


import com.pragma.serviceStock.domain.model.Articulo;
import com.pragma.serviceStock.domain.spi.IArticuloPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ArticuloUseCaseTest {

    @InjectMocks
    private ArticuloUseCase articuloUseCase;

    @Mock
    private IArticuloPersistencePort articuloPersistencePort;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveArticulo() {
        Articulo articulo = new Articulo(1L, "Articulo1", "Descripción", 10, 100.0, 1L, 1L);
        when(articuloPersistencePort.saveArticulo(any(Articulo.class))).thenReturn(articulo);

        Articulo result = articuloUseCase.saveArticulo(articulo);

        assertEquals(articulo, result);
        verify(articuloPersistencePort, times(1)).saveArticulo(articulo);
    }

    @Test
    void testGetArticuloById() {
        Articulo articulo = new Articulo(1L, "Articulo1", "Descripción", 10, 100.0, 1L, 1L);
        when(articuloPersistencePort.getArticuloById(1L)).thenReturn(Optional.of(articulo));

        Optional<Articulo> result = articuloUseCase.getArticuloById(1L);

        assertEquals(Optional.of(articulo), result);
        verify(articuloPersistencePort, times(1)).getArticuloById(1L);
    }

    @Test
    void testGetAllArticulos() {
        List<Articulo> articulos = List.of(
                new Articulo(1L, "Articulo1", "Descripción", 10, 100.0, 1L, 1L),
                new Articulo(2L, "Articulo2", "Descripción2", 5, 50.0, 2L, 2L)
        );
        when(articuloPersistencePort.getAllArticulos()).thenReturn(articulos);

        List<Articulo> result = articuloUseCase.getAllArticulos();

        assertEquals(articulos, result);
        verify(articuloPersistencePort, times(1)).getAllArticulos();
    }

    @Test
    void testDeleteArticuloById() {
        doNothing().when(articuloPersistencePort).deleteArticuloById(1L);

        articuloUseCase.deleteArticuloById(1L);

        verify(articuloPersistencePort, times(1)).deleteArticuloById(1L);
    }

    @Test
    void testGetArticulosOrderedBy() {
        List<Articulo> articulos = List.of(
                new Articulo(1L, "Articulo1", "Descripción", 10, 100.0, 1L, 1L),
                new Articulo(2L, "Articulo2", "Descripción2", 5, 50.0, 2L, 2L)
        );
        when(articuloPersistencePort.getArticulosOrderedBy("nombre", "asc")).thenReturn(articulos);

        List<Articulo> result = articuloUseCase.getArticulosOrderedBy("nombre", "asc");

        assertEquals(articulos, result);
        verify(articuloPersistencePort, times(1)).getArticulosOrderedBy("nombre", "asc");
    }
}
