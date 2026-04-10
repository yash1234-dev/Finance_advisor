package com.financeadvisor.dto;

/**
 * Data Transfer Object for incoming transaction requests.
 * Separates the API contract from the internal entity.
 */
public class TransactionDTO {

    private String description;
    private Double amount;
    private String type;     // "INCOME" or "EXPENSE"
    private String category;
    private String date;     // ISO format: "2025-04-10"

    // --- Getters and Setters ---

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
