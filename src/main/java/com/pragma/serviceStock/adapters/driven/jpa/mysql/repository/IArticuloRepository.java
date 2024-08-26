package com.pragma.serviceStock.adapters.driven.jpa.mysql.repository;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.entity.ArticuloEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IArticuloRepository extends JpaRepository<ArticuloEntity, Long> {
    Optional<ArticuloEntity> findByNameContaining(String name);
    Optional<ArticuloEntity> findByName(String name);
    Page<ArticuloEntity> findAll(Pageable pageable);
}
