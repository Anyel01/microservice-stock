package com.pragma.serviceStock.adapters.driving.http.adapter;

import com.pragma.serviceStock.domain.api.IMarcaServicePort;
import com.pragma.serviceStock.adapters.driving.http.dto.request.AddMarcaRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.request.UpdateMarcaRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.response.MarcaResponse;
import com.pragma.serviceStock.adapters.driving.http.mapper.IMarcaRequestMapper;
import com.pragma.serviceStock.adapters.driving.http.mapper.IMarcaResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marcas")
@RequiredArgsConstructor
public class MarcaRestControllerAdapter {
    private final IMarcaServicePort marcaServicePort;
    private final IMarcaRequestMapper marcaRequestMapper;
    private final IMarcaResponseMapper marcaResponseMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addMarca(@RequestBody AddMarcaRequest addMarcaRequest) {
        marcaServicePort.saveMarca(marcaRequestMapper.toMarca(addMarcaRequest));
    }

    @PutMapping("/{name}")
    public void updateMarca(@PathVariable String name, @RequestBody UpdateMarcaRequest updateMarcaRequest) {
        marcaServicePort.updateMarca(name, marcaRequestMapper.toMarca(updateMarcaRequest));
    }

    @GetMapping
    public List<MarcaResponse> getAllMarcas(@RequestParam Integer page, @RequestParam Integer size,
                                            @RequestParam String sortField, @RequestParam String sortOrder) {
        return marcaResponseMapper.toResponseList(marcaServicePort.getAllMarcas(page, size, sortField, sortOrder));
    }
}
