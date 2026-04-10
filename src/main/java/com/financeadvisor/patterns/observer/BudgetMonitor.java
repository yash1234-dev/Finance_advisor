package com.financeadvisor.patterns.observer;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * OBSERVER PATTERN — Concrete Subject.
 * Maintains a list of observers and notifies them when budget events occur.
 * Demonstrates Inheritance (implements BudgetSubject) and Polymorphism.
 */
@Component
public class BudgetMonitor implements BudgetSubject {

    private final List<BudgetObserver> observers = new ArrayList<>();

    @Override
    public void registerObserver(BudgetObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(BudgetObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message, String severity, Integer month, Integer year) {
        for (BudgetObserver observer : observers) {
            observer.update(message, severity, month, year);
        }
    }
}
