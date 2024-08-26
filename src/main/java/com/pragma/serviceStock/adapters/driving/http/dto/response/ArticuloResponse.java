package com.pragma.serviceStock.adapters.driving.http.dto.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArticuloResponse {
    private Long id;
    private String name;
    private String description;
    private Integer amount;
    private Double price;

}
