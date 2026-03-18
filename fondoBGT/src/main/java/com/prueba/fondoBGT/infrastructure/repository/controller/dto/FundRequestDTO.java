package com.prueba.fondoBGT.infrastructure.repository.controller.dto;

import jakarta.validation.constraints.*;

public class FundRequestDTO {

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    public String name;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than 0")
    private Double minimunAmount;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 3, message = "Name must be 3 characters")
    private String category;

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
