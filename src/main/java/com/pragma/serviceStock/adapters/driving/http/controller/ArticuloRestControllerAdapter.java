package com.pragma.serviceStock.adapters.driving.http.controller;

import com.pragma.serviceStock.adapters.driving.http.dto.request.AddArticuloRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.request.UpdateArticuloRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.response.ArticuloResponse;
import com.pragma.serviceStock.adapters.driving.http.mapper.IArticuloRequestMapper;
import com.pragma.serviceStock.adapters.driving.http.mapper.IArticuloResponseMapper;
import com.pragma.serviceStock.domain.api.IArticuloServicePort;
import com.pragma.serviceStock.domain.model.Articulo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/articulos")
public class ArticuloRestControllerAdapter {

    private final IArticuloServicePort articuloServicePort;
    private final IArticuloRequestMapper articuloRequestMapper;
    private final IArticuloResponseMapper articuloResponseMapper;

    public ArticuloRestControllerAdapter(IArticuloServicePort articuloServicePort,
                                         IArticuloRequestMapper articuloRequestMapper,
                                         IArticuloResponseMapper articuloResponseMapper) {
        this.articuloServicePort = articuloServicePort;
        this.articuloRequestMapper = articuloRequestMapper;
        this.articuloResponseMapper = articuloResponseMapper;
    }

    @PostMapping
    public ResponseEntity<ArticuloResponse> addArticulo(@RequestBody AddArticuloRequest addArticuloRequest) {
        Articulo articulo = articuloRequestMapper.toDomain(addArticuloRequest);
        Articulo addedArticulo = articuloServicePort.addArticulo(articulo);
        ArticuloResponse response = articuloResponseMapper.toResponse(Optional.ofNullable(addedArticulo));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArticuloResponse> updateArticulo(@PathVariable Long id, @RequestBody UpdateArticuloRequest updateArticuloRequest) {
        Articulo articulo = articuloRequestMapper.toDomain(updateArticuloRequest);
        articulo.setId(String.valueOf(id));
        Articulo updatedArticulo = articuloServicePort.updateArticulo(articulo);
        ArticuloResponse response = articuloResponseMapper.toResponse(Optional.ofNullable(updatedArticulo));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticulo(@PathVariable Long id) {
        articuloServicePort.deleteArticulo(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ArticuloResponse>> getAllArticulos() {
        List<ArticuloResponse> responseList = articuloResponseMapper.toResponseList(articuloServicePort.getAllArticulos());
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArticuloResponse> getArticuloById(@PathVariable Long id) {
        Optional<Articulo> articulo = articuloServicePort.getArticuloById(id);
        return articulo != null ? ResponseEntity.ok(articuloResponseMapper.toResponse(articulo)) : ResponseEntity.notFound().build();
    }
}
