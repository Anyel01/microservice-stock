package com.pragma.serviceStock.adapters.driven.jpa.mysql.repository;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.MarcaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IMarcaRepository extends JpaRepository<MarcaEntity, Long> {
    Optional<MarcaEntity> findByName(String name);
}
