package com.pragma.serviceStock.adapters.driving.http.mapper;

import com.pragma.serviceStock.adapters.driving.http.dto.response.CategoriaResponse;
import com.pragma.serviceStock.domain.model.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ICategoriaResponseMapper {

    CategoriaResponse toCategoriaResponse(Categoria categoria);

}
