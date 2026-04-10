package com.financeadvisor.model;

import jakarta.persistence.*;

/**
 * Entity representing a monthly budget with a spending limit.
 * Demonstrates Encapsulation — private fields with controlled access.
 */
@Entity
@Table(name = "budgets")
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer month; // 1–12

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false)
    private Double budgetLimit;

    @Column(nullable = false)
    private Double currentSpending;

    // --- Constructors ---

    public Budget() {
        this.currentSpending = 0.0;
    }

    public Budget(Integer month, Integer year, Double budgetLimit) {
        this.month = month;
        this.year = year;
        this.budgetLimit = budgetLimit;
        this.currentSpending = 0.0;
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Double getCurrentSpending() {
        return currentSpending;
    }

    public void setCurrentSpending(Double currentSpending) {
        this.currentSpending = currentSpending;
    }

    /** Check if spending has exceeded the budget threshold (80%). */
    public boolean isThresholdExceeded() {
        return currentSpending >= (budgetLimit * 0.8);
    }

    /** Check if budget limit is fully exceeded. */
    public boolean isLimitExceeded() {
        return currentSpending > budgetLimit;
    }
}
