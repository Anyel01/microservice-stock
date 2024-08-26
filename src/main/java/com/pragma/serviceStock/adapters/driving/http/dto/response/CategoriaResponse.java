package com.pragma.serviceStock.adapters.driving.http.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CategoriaResponse {
    private final Long id;
    private final String name;
    private final String description;
}
