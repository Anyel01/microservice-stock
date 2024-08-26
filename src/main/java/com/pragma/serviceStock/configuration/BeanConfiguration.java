package com.pragma.serviceStock.configuration;

import com.pragma.serviceStock.adapters.driven.jpa.mysql.adapter.ArticuloAdapter;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.adapter.CategoriaAdapter;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper.IArticuloEntityMapper;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.mapper.ICategoriaEntityMapper;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.repository.IArticuloRepository;
import com.pragma.serviceStock.adapters.driven.jpa.mysql.repository.ICategoriaRepository;
import com.pragma.serviceStock.domain.api.IArticuloServicePort;
import com.pragma.serviceStock.domain.api.ICategoriaServicePort;
import com.pragma.serviceStock.domain.spi.IArticuloPersistencePort;
import com.pragma.serviceStock.domain.spi.ICategoriaPersistencePort;
import com.pragma.serviceStock.domain.api.usecase.ArticuloUseCase;
import com.pragma.serviceStock.domain.api.usecase.CategoriaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final ICategoriaRepository categoriaRepository;
    private final ICategoriaEntityMapper categoriaEntityMapper;
    private final IArticuloRepository articuloRepository;
    private final IArticuloEntityMapper articuloEntityMapper;

    @Bean
    public ICategoriaPersistencePort categoriaPersistencePort() {
        return new CategoriaAdapter(categoriaRepository, categoriaEntityMapper);
    }

    @Bean
    public ICategoriaServicePort categoriaServicePort() {
        return new CategoriaUseCase(categoriaPersistencePort());
    }

    @Bean
    public IArticuloPersistencePort articuloPersistencePort() {
        return new ArticuloAdapter(articuloRepository, articuloEntityMapper);
    }

    @Bean
    public IArticuloServicePort articuloServicePort() {
        return new ArticuloUseCase(articuloPersistencePort());
    }
}
