package com.pragma.serviceStock.adapters.driving.http.mapper;

import com.pragma.serviceStock.adapters.driving.http.dto.response.MarcaResponse;
import com.pragma.serviceStock.domain.model.Marca;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface IMarcaResponseMapper {
    MarcaResponse toResponse(Marca marca);
    List<MarcaResponse> toResponseList(List<Marca> marcas);
}
