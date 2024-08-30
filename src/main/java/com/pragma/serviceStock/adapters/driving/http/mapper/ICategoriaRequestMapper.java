package com.pragma.serviceStock.adapters.driving.http.mapper;

import com.pragma.serviceStock.adapters.driving.http.dto.request.AddCategoriaRequest;
import com.pragma.serviceStock.adapters.driving.http.dto.request.UpdateCategoriaRequest;
import com.pragma.serviceStock.domain.model.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;



@Mapper(componentModel = "spring")
public interface ICategoriaRequestMapper {

    @Mapping(target = "id", ignore = true)
    Categoria addRequestToCategoria(AddCategoriaRequest addCategoriaRequest);

    Categoria updateRequestToCategoria(UpdateCategoriaRequest updateCategoriaRequest);
}
