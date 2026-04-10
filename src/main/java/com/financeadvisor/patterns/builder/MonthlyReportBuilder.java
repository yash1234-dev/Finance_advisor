package com.financeadvisor.patterns.builder;

import com.financeadvisor.model.FinancialReport;
import com.financeadvisor.model.Transaction;
import com.financeadvisor.repository.TransactionRepository;

import java.util.List;

/**
 * BUILDER PATTERN — Concrete builder for monthly financial reports.
 * Inherits the contract from ReportBuilder (Polymorphism).
 * Encapsulates the complex construction logic for a FinancialReport.
 */
public class MonthlyReportBuilder implements ReportBuilder {

    private final TransactionRepository transactionRepository;

    private Integer month;
    private Integer year;
    private Double totalIncome = 0.0;
    private Double totalExpense = 0.0;
    private Double savings = 0.0;
    private String summary = "";

    public MonthlyReportBuilder(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public ReportBuilder setMonth(Integer month) {
        this.month = month;
        return this;
    }

    @Override
    public ReportBuilder setYear(Integer year) {
        this.year = year;
        return this;
    }

    @Override
    public ReportBuilder calculateIncome() {
        List<Transaction> incomes = transactionRepository
                .findByTypeAndMonthAndYear("INCOME", month, year);
        this.totalIncome = incomes.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
        return this;
    }

    @Override
    public ReportBuilder calculateExpense() {
        List<Transaction> expenses = transactionRepository
                .findByTypeAndMonthAndYear("EXPENSE", month, year);
        this.totalExpense = expenses.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
        return this;
    }

    @Override
    public ReportBuilder calculateSavings() {
        this.savings = this.totalIncome - this.totalExpense;
        return this;
    }

    @Override
    public ReportBuilder generateSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Monthly Report for %02d/%d\n", month, year));
        sb.append(String.format("Total Income:  ₹%.2f\n", totalIncome));
        sb.append(String.format("Total Expense: ₹%.2f\n", totalExpense));
        sb.append(String.format("Net Savings:   ₹%.2f\n", savings));

        if (savings < 0) {
            sb.append("⚠ Warning: You are spending more than you earn!");
        } else if (savings < totalIncome * 0.2) {
            sb.append("💡 Tip: Try to save at least 20% of your income.");
        } else {
            sb.append("✅ Great job! Your savings are on track.");
        }
        this.summary = sb.toString();
        return this;
    }

    @Override
    public FinancialReport build() {
        return new FinancialReport.Builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .savings(savings)
                .summary(summary)
                .month(month)
                .year(year)
                .build();
    }
}
