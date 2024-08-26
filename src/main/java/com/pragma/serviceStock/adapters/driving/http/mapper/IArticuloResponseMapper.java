package com.pragma.serviceStock.adapters.driving.http.mapper;

import com.pragma.serviceStock.adapters.driving.http.dto.response.ArticuloResponse;
import com.pragma.serviceStock.domain.model.Articulo;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring")
public interface IArticuloResponseMapper {

    ArticuloResponse toResponse(Optional<Articulo> articulo);

    List<ArticuloResponse> toResponseList(List<Articulo> articulos);
}
