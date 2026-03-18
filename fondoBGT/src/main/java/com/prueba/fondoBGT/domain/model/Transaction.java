package com.prueba.fondoBGT.domain.model;

import java.time.LocalDateTime;

public class Transaction {

    private String id;
    private String userId;
    private String fundId;
    private String type;
    private Double amount;
    private LocalDateTime date;

    public Transaction(String id, String userId, String fundId, String type, Double amount, LocalDateTime date) {
        this.id = id;
        this.userId = userId;
        this.fundId = fundId;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public Transaction() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFundId() {
        return fundId;
    }

    public void setFundId(String fundId) {
        this.fundId = fundId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
