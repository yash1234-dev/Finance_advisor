package com.financeadvisor.patterns.observer;

/**
 * OBSERVER PATTERN — Subject interface.
 * Defines the contract for registering, removing, and notifying observers.
 * Demonstrates Abstraction.
 */
public interface BudgetSubject {

    void registerObserver(BudgetObserver observer);

    void removeObserver(BudgetObserver observer);

    void notifyObservers(String message, String severity, Integer month, Integer year);
}
