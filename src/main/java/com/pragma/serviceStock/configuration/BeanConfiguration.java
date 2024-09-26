package com.pragma.serviceStock.configuration;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.adapter.CategoriaAdapter;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper.ICategoriaEntityMapper;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.repository.ICategoriaRepository;
import com.pragma.serviceStock.domain.api.ICategoriaServicePort;
import com.pragma.serviceStock.domain.api.usecase.CategoriaUseCase;
import com.pragma.serviceStock.domain.spi.ICategoriaPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final ICategoriaRepository categoriaRepository;
    private final ICategoriaEntityMapper categoriaEntityMapper;


    @Bean
    public ICategoriaPersistencePort categoriaPersistencePort() {
        return new CategoriaAdapter(categoriaRepository, categoriaEntityMapper);
    }

    @Bean
    public ICategoriaServicePort categoriaServicePort() {
        return new CategoriaUseCase(categoriaPersistencePort());
    }

    }
