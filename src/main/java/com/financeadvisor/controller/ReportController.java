package com.financeadvisor.controller;

import com.financeadvisor.model.FinancialReport;
import com.financeadvisor.patterns.facade.FinanceFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for report generation.
 * Delegates to FinanceFacade which uses the Builder Pattern internally.
 */
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final FinanceFacade financeFacade;

    public ReportController(FinanceFacade financeFacade) {
        this.financeFacade = financeFacade;
    }

    /** GET /api/reports/monthly?month=4&year=2025 — Generate monthly report. */
    @GetMapping("/monthly")
    public ResponseEntity<FinancialReport> getMonthlyReport(
            @RequestParam int month, @RequestParam int year) {
        FinancialReport report = financeFacade.generateReport(month, year);
        return ResponseEntity.ok(report);
    }
}
