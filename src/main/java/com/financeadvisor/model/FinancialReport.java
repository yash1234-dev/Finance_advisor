package com.financeadvisor.model;

/**
 * Immutable report object constructed via the Builder Pattern.
 * Not a JPA entity — it is generated on-the-fly from transaction data.
 */
public class FinancialReport {

    private final Double totalIncome;
    private final Double totalExpense;
    private final Double savings;
    private final String summary;
    private final Integer month;
    private final Integer year;

    // Private constructor — forces construction through Builder
    private FinancialReport(Double totalIncome, Double totalExpense,
                            Double savings, String summary,
                            Integer month, Integer year) {
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.savings = savings;
        this.summary = summary;
        this.month = month;
        this.year = year;
    }

    // --- Getters only (immutable) ---

    public Double getTotalIncome() {
        return totalIncome;
    }

    public Double getTotalExpense() {
        return totalExpense;
    }

    public Double getSavings() {
        return savings;
    }

    public String getSummary() {
        return summary;
    }

    public Integer getMonth() {
        return month;
    }

    public Integer getYear() {
        return year;
    }

    /**
     * Static inner builder — provides a fluent API to construct FinancialReport.
     * This is part of the Builder Pattern implementation.
     */
    public static class Builder {
        private Double totalIncome;
        private Double totalExpense;
        private Double savings;
        private String summary;
        private Integer month;
        private Integer year;

        public Builder totalIncome(Double totalIncome) {
            this.totalIncome = totalIncome;
            return this;
        }

        public Builder totalExpense(Double totalExpense) {
            this.totalExpense = totalExpense;
            return this;
        }

        public Builder savings(Double savings) {
            this.savings = savings;
            return this;
        }

        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        public Builder month(Integer month) {
            this.month = month;
            return this;
        }

        public Builder year(Integer year) {
            this.year = year;
            return this;
        }

        public FinancialReport build() {
            return new FinancialReport(totalIncome, totalExpense, savings, summary, month, year);
        }
    }
}
