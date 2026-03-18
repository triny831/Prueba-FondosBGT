package com.prueba.fondoBGT.infrastructure.repository.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "funds")
public class FundEntity {

    @Id
    private String id;
    private String name;
    private Double minimunAmount;
    private String category;

    public FundEntity(String id, String name, Double minimunAmount, String category) {
        this.id = id;
        this.name = name;
        this.minimunAmount = minimunAmount;
        this.category = category;
    }

    public FundEntity() {
    }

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
