package com.financeadvisor.patterns.observer;

/**
 * OBSERVER PATTERN — Observer interface.
 * Any class implementing this will be notified when the budget state changes.
 * Demonstrates Abstraction and Polymorphism.
 */
public interface BudgetObserver {

    /** Called when the budget threshold or limit is breached. */
    void update(String message, String severity, Integer month, Integer year);
}
