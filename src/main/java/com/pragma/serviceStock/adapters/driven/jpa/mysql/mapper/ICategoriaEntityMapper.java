package com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.CategoriaEntity;
import com.pragma.serviceStock.domain.model.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface ICategoriaEntityMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    Categoria toModel(CategoriaEntity categoriaEntity);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    CategoriaEntity toEntity(Categoria categoria);

}
