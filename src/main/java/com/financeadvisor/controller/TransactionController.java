package com.financeadvisor.controller;

import com.financeadvisor.dto.TransactionDTO;
import com.financeadvisor.model.Transaction;
import com.financeadvisor.patterns.facade.FinanceFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for transaction endpoints.
 * Delegates all work to FinanceFacade (Facade Pattern).
 */
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final FinanceFacade financeFacade;

    public TransactionController(FinanceFacade financeFacade) {
        this.financeFacade = financeFacade;
    }

    /** POST /api/transactions — Add a new transaction. */
    @PostMapping
    public ResponseEntity<Transaction> addTransaction(@RequestBody TransactionDTO dto) {
        Transaction saved = financeFacade.addTransaction(dto);
        return ResponseEntity.ok(saved);
    }

    /** GET /api/transactions — Get all transactions. */
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(financeFacade.getAllTransactions());
    }

    /** GET /api/transactions/month?month=4&year=2025 — Get transactions for a month. */
    @GetMapping("/month")
    public ResponseEntity<List<Transaction>> getByMonth(
            @RequestParam int month, @RequestParam int year) {
        return ResponseEntity.ok(financeFacade.getTransactionsByMonth(month, year));
    }
}
