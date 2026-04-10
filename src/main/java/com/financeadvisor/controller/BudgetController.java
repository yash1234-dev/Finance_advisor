package com.financeadvisor.controller;

import com.financeadvisor.dto.BudgetDTO;
import com.financeadvisor.model.Alert;
import com.financeadvisor.model.Budget;
import com.financeadvisor.patterns.facade.FinanceFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for budget and alert endpoints.
 * Delegates all work to FinanceFacade (Facade Pattern).
 */
@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final FinanceFacade financeFacade;

    public BudgetController(FinanceFacade financeFacade) {
        this.financeFacade = financeFacade;
    }

    /** POST /api/budgets — Set a monthly budget. */
    @PostMapping
    public ResponseEntity<Budget> setBudget(@RequestBody BudgetDTO dto) {
        Budget budget = financeFacade.setBudget(dto);
        return ResponseEntity.ok(budget);
    }

    /** GET /api/budgets — Get all budgets. */
    @GetMapping
    public ResponseEntity<List<Budget>> getAllBudgets() {
        return ResponseEntity.ok(financeFacade.getAllBudgets());
    }

    /** GET /api/budgets/month?month=4&year=2025 — Get budget for a month. */
    @GetMapping("/month")
    public ResponseEntity<Budget> getBudget(@RequestParam int month, @RequestParam int year) {
        Optional<Budget> budget = financeFacade.getBudget(month, year);
        return budget.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** GET /api/budgets/alerts — Get all alerts. */
    @GetMapping("/alerts")
    public ResponseEntity<List<Alert>> getAllAlerts() {
        return ResponseEntity.ok(financeFacade.getAllAlerts());
    }

    /** GET /api/budgets/alerts/month?month=4&year=2025 — Get alerts for a month. */
    @GetMapping("/alerts/month")
    public ResponseEntity<List<Alert>> getAlertsByMonth(
            @RequestParam int month, @RequestParam int year) {
        return ResponseEntity.ok(financeFacade.getAlertsByMonth(month, year));
    }
}
