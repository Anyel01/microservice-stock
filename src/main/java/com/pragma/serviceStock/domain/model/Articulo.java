package com.pragma.serviceStock.domain.model;

public class Articulo {

    private String id;
    private String name;
    private String description;
    private int amount;  // Nueva propiedad
    private double price;  // Nueva propiedad

    public Articulo(Long id, String name, String description, int amount, double price) {
        this.id = String.valueOf(id);
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.price = price;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
