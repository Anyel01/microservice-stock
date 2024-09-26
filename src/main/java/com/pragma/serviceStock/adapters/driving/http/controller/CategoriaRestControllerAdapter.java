package com.pragma.serviceStock.adapters.driving.http.controller;

import com.pragma.serviceStock.adapters.driving.http.dto.request.AddCategoriaRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.response.CategoriaResponse;
import com.pragma.serviceStock.adapters.driving.http.mapper.ICategoriaRequestMapper;
import com.pragma.serviceStock.adapters.driving.http.mapper.ICategoriaResponseMapper;
import com.pragma.serviceStock.domain.api.ICategoriaServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
@RequiredArgsConstructor
public class CategoriaRestControllerAdapter {

    private final ICategoriaServicePort categoriaServicePort;
    private final ICategoriaRequestMapper categoriaRequestMapper;
    private final ICategoriaResponseMapper categoriaResponseMapper;

    @PostMapping("/")
    public ResponseEntity<Void> addCategoria(@RequestBody AddCategoriaRequest request) {
        categoriaServicePort.saveCategoria(categoriaRequestMapper.addRequestToCategoria(request));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
