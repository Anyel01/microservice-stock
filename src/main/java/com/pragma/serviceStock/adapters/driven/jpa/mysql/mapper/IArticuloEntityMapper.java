package com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper;


import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.ArticuloEntity;
import com.pragma.serviceStock.domain.model.Articulo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IArticuloEntityMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    ArticuloEntity toEntity(Articulo articulo);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    Articulo toDomain(ArticuloEntity articuloEntity);
}
