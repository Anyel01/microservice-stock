package com.pragma.serviceStock.adapters.driving.http.mapper;

import com.pragma.serviceStock.adapters.driving.http.dto.request.AddArticuloRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.request.UpdateArticuloRequest;
import com.pragma.serviceStock.domain.model.Articulo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IArticuloRequestMapper {

    Articulo toDomain(AddArticuloRequest addArticuloRequest);

    Articulo toDomain(UpdateArticuloRequest updateArticuloRequest);
}
