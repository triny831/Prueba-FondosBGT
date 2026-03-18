package com.prueba.fondoBGT.infrastructure.repository.controller.dto;

public class FundResponseDTO {

    private String id;
    private String name;
    private Double minimunAmount;
    private String category;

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

    public Double getMinimunAmount() {
        return minimunAmount;
    }

    public void setMinimunAmount(Double minimunAmount) {
        this.minimunAmount = minimunAmount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
