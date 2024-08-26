package com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.MarcaEntity;
import com.pragma.serviceStock.domain.model.Marca;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper
public interface IMarcaEntityMapper {
    MarcaEntity toEntity(Marca marca);
    Marca toModel(MarcaEntity marcaEntity);
    List<Marca> toModelList(List<MarcaEntity> marcaEntities);
}
