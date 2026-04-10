package com.financeadvisor.patterns.builder;

import com.financeadvisor.model.FinancialReport;

/**
 * BUILDER PATTERN — Director class.
 * Orchestrates the building steps in the correct order.
 * Clients call the director instead of manually chaining builder steps.
 */
public class ReportDirector {

    private final ReportBuilder builder;

    public ReportDirector(ReportBuilder builder) {
        this.builder = builder;
    }

    /** Construct a complete monthly financial report. */
    public FinancialReport constructReport(Integer month, Integer year) {
        return builder
                .setMonth(month)
                .setYear(year)
                .calculateIncome()
                .calculateExpense()
                .calculateSavings()
                .generateSummary()
                .build();
    }
}
