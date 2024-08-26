package com.pragma.serviceStock.adapters.driving.http.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UpdateCategoriaRequest {
    private final Long id;
    private final String name;
    private final String description;
}