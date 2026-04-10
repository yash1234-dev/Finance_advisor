package com.financeadvisor.dto;

/**
 * Data Transfer Object for incoming budget requests.
 */
public class BudgetDTO {

    private Integer month;
    private Integer year;
    private Double budgetLimit;

    // --- Getters and Setters ---

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Double getBudgetLimit() {
        return budgetLimit;
    }

    public void setBudgetLimit(Double budgetLimit) {
        this.budgetLimit = budgetLimit;
    }
}
