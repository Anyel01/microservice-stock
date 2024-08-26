package com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.CategoriaEntity;
import com.pragma.serviceStock.domain.model.Categoria;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {IArticuloEntityMapper.class})
public interface ICategoriaEntityMapper {

    Categoria toModel(CategoriaEntity categoriaEntity);

    CategoriaEntity toEntity(Categoria categoria);

    List<Categoria> toModelList(List<CategoriaEntity> categoriaEntities);
}
