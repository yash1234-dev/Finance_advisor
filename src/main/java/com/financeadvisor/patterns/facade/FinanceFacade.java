package com.financeadvisor.patterns.facade;

import com.financeadvisor.dto.BudgetDTO;
import com.financeadvisor.dto.TransactionDTO;
import com.financeadvisor.model.*;
import com.financeadvisor.service.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * FACADE PATTERN — Single entry point for all finance operations.
 * Internally coordinates TransactionService, BudgetService, ReportService,
 * and NotificationService so that controllers remain thin.
 */
@Component
public class FinanceFacade {

    private final TransactionService transactionService;
    private final BudgetService budgetService;
    private final ReportService reportService;
    private final NotificationService notificationService;

    public FinanceFacade(TransactionService transactionService,
                         BudgetService budgetService,
                         ReportService reportService,
                         NotificationService notificationService) {
        this.transactionService = transactionService;
        this.budgetService = budgetService;
        this.reportService = reportService;
        this.notificationService = notificationService;
    }

    // ===== Transaction Operations =====

    /**
     * Add a transaction and automatically update budget spending for that month.
     * This is where the Facade shines — it coordinates two services in one call.
     */
    public Transaction addTransaction(TransactionDTO dto) {
        Transaction saved = transactionService.addTransaction(dto);

        // If it is an expense, recalculate monthly spending and check budget
        if ("EXPENSE".equalsIgnoreCase(dto.getType())) {
            LocalDate date = LocalDate.parse(dto.getDate());
            int month = date.getMonthValue();
            int year = date.getYear();
            Double totalExpense = transactionService.getTotalExpenseForMonth(month, year);
            budgetService.updateSpending(month, year, totalExpense);
        }

        return saved;
    }

    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    public List<Transaction> getTransactionsByMonth(int month, int year) {
        return transactionService.getTransactionsByMonth(month, year);
    }

    // ===== Budget Operations =====

    /**
     * Set/update a budget and re-evaluate alerts against the new limit.
     * Facade coordinates: clear stale alerts → save budget → recheck spending.
     */
    public Budget setBudget(BudgetDTO dto) {
        // 1. Clear old alerts that were based on the previous limit
        notificationService.clearAlertsForMonth(dto.getMonth(), dto.getYear());

        // 2. Save the new/updated budget
        Budget budget = budgetService.setBudget(dto);

        // 3. Re-evaluate current spending against the new limit
        Double totalExpense = transactionService.getTotalExpenseForMonth(dto.getMonth(), dto.getYear());
        budgetService.updateSpending(dto.getMonth(), dto.getYear(), totalExpense);

        return budget;
    }

    public Optional<Budget> getBudget(int month, int year) {
        return budgetService.getBudget(month, year);
    }

    public List<Budget> getAllBudgets() {
        return budgetService.getAllBudgets();
    }

    // ===== Report Operations =====

    public FinancialReport generateReport(int month, int year) {
        return reportService.generateMonthlyReport(month, year);
    }

    // ===== Alert / Notification Operations =====

    public List<Alert> getAllAlerts() {
        return notificationService.getAllAlerts();
    }

    public List<Alert> getAlertsByMonth(int month, int year) {
        return notificationService.getAlertsByMonth(month, year);
    }
}
