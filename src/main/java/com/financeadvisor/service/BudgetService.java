package com.financeadvisor.service;

import com.financeadvisor.dto.BudgetDTO;
import com.financeadvisor.model.Budget;
import com.financeadvisor.patterns.observer.BudgetMonitor;
import com.financeadvisor.repository.BudgetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service handling budget business logic.
 * Integrates with the Observer pattern to fire alerts when thresholds are breached.
 */
@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final BudgetMonitor budgetMonitor;

    public BudgetService(BudgetRepository budgetRepository, BudgetMonitor budgetMonitor) {
        this.budgetRepository = budgetRepository;
        this.budgetMonitor = budgetMonitor;
    }

    /** Create or update a monthly budget. */
    public Budget setBudget(BudgetDTO dto) {
        Optional<Budget> existing = budgetRepository.findByMonthAndYear(dto.getMonth(), dto.getYear());

        Budget budget;
        if (existing.isPresent()) {
            budget = existing.get();
            budget.setBudgetLimit(dto.getBudgetLimit());
        } else {
            budget = new Budget(dto.getMonth(), dto.getYear(), dto.getBudgetLimit());
        }
        return budgetRepository.save(budget);
    }

    /** Update current spending and check thresholds — triggers Observer notifications. */
    public void updateSpending(int month, int year, Double totalExpense) {
        Optional<Budget> optBudget = budgetRepository.findByMonthAndYear(month, year);
        if (optBudget.isEmpty()) return;

        Budget budget = optBudget.get();
        budget.setCurrentSpending(totalExpense);
        budgetRepository.save(budget);

        // Check threshold (80%) — fire WARNING
        if (budget.isThresholdExceeded() && !budget.isLimitExceeded()) {
            String msg = String.format(
                    "Spending (₹%.2f) has reached 80%% of your budget (₹%.2f).",
                    totalExpense, budget.getBudgetLimit());
            budgetMonitor.notifyObservers(msg, "WARNING", month, year);
        }

        // Check full breach — fire CRITICAL
        if (budget.isLimitExceeded()) {
            String msg = String.format(
                    "Spending (₹%.2f) has EXCEEDED your budget limit (₹%.2f)!",
                    totalExpense, budget.getBudgetLimit());
            budgetMonitor.notifyObservers(msg, "CRITICAL", month, year);
        }
    }

    /** Get the budget for a specific month. */
    public Optional<Budget> getBudget(int month, int year) {
        return budgetRepository.findByMonthAndYear(month, year);
    }

    /** Get all budgets. */
    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }
}
