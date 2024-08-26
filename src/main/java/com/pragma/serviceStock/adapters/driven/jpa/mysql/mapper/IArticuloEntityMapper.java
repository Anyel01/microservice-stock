package com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper;


import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.ArticuloEntity;
import com.pragma.serviceStock.domain.model.Articulo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IArticuloEntityMapper {

    ArticuloEntity toEntity(Articulo articulo);

    Articulo toDomain(ArticuloEntity articuloEntity);
}
