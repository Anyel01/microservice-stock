package com.pragma.serviceStock.adapters.driving.http.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateArticuloRequest {
    private String name;
    private String description;
    private Integer amount;
    private Double price;

}
