package com.financeadvisor.patterns.observer;

import com.financeadvisor.model.Alert;
import com.financeadvisor.repository.AlertRepository;
import org.springframework.stereotype.Component;

/**
 * OBSERVER PATTERN — Concrete Observer #2.
 * Persists budget alerts to the database so they can be shown in the UI.
 * Demonstrates Inheritance (implements BudgetObserver) and Polymorphism.
 */
@Component
public class NotificationObserver implements BudgetObserver {

    private final AlertRepository alertRepository;

    public NotificationObserver(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Override
    public void update(String message, String severity, Integer month, Integer year) {
        Alert alert = new Alert(message, severity, month, year);
        alertRepository.save(alert);
    }
}
