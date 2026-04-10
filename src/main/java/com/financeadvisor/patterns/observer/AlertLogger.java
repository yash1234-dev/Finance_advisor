package com.financeadvisor.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * OBSERVER PATTERN — Concrete Observer #1.
 * Logs budget alerts to the application console/log.
 * Demonstrates Inheritance (implements BudgetObserver) and Polymorphism.
 */
@Component
public class AlertLogger implements BudgetObserver {

    private static final Logger logger = LoggerFactory.getLogger(AlertLogger.class);

    @Override
    public void update(String message, String severity, Integer month, Integer year) {
        logger.warn("[BUDGET ALERT][{}] Month: {}/{} — {}", severity, month, year, message);
    }
}
