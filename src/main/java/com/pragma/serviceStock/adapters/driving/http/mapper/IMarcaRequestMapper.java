package com.pragma.serviceStock.adapters.driving.http.mapper;

import com.pragma.serviceStock.adapters.driving.http.dto.request.AddMarcaRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.request.UpdateMarcaRequest;
import com.pragma.serviceStock.domain.model.Marca;
import org.mapstruct.Mapper;

@Mapper
public interface IMarcaRequestMapper {
    Marca toMarca(AddMarcaRequest addMarcaRequest);
    Marca toMarca(UpdateMarcaRequest updateMarcaRequest);
}
