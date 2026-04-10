package com.financeadvisor.patterns.builder;

import com.financeadvisor.model.FinancialReport;

/**
 * BUILDER PATTERN — Abstract builder interface.
 * Defines the contract for constructing a FinancialReport step by step.
 * Demonstrates Abstraction and Polymorphism (multiple builders can implement this).
 */
public interface ReportBuilder {

    ReportBuilder setMonth(Integer month);

    ReportBuilder setYear(Integer year);

    ReportBuilder calculateIncome();

    ReportBuilder calculateExpense();

    ReportBuilder calculateSavings();

    ReportBuilder generateSummary();

    FinancialReport build();
}
