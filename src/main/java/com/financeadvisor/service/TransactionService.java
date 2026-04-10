package com.financeadvisor.service;

import com.financeadvisor.dto.TransactionDTO;
import com.financeadvisor.model.Transaction;
import com.financeadvisor.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Service handling transaction business logic.
 */
@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    /** Create and persist a new transaction from DTO. */
    public Transaction addTransaction(TransactionDTO dto) {
        Transaction transaction = new Transaction(
                dto.getDescription(),
                dto.getAmount(),
                dto.getType().toUpperCase(),
                dto.getCategory(),
                LocalDate.parse(dto.getDate())
        );
        return transactionRepository.save(transaction);
    }

    /** Retrieve all transactions. */
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    /** Retrieve transactions for a specific month and year. */
    public List<Transaction> getTransactionsByMonth(int month, int year) {
        return transactionRepository.findByMonthAndYear(month, year);
    }

    /** Calculate total expenses for a given month. */
    public Double getTotalExpenseForMonth(int month, int year) {
        return transactionRepository
                .findByTypeAndMonthAndYear("EXPENSE", month, year)
                .stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
}
