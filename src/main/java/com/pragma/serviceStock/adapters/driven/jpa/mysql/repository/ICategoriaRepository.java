package com.pragma.serviceStock.adapters.driven.jpa.mysql.repository;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICategoriaRepository extends JpaRepository<CategoriaEntity, Long> {


    Optional<CategoriaEntity> findByNameContaining(String name);

    Optional<CategoriaEntity> findByName(String name);
}
