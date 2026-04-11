package com.financeadvisor.service;

import com.financeadvisor.model.Alert;
import com.financeadvisor.repository.AlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service for retrieving persisted budget alerts.
 */
@Service
public class NotificationService {

    private final AlertRepository alertRepository;

    public NotificationService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    /** Get all alerts. */
    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    /** Get alerts for a specific month. */
    public List<Alert> getAlertsByMonth(int month, int year) {
        return alertRepository.findByMonthAndYear(month, year);
    }

    /** Clear all alerts for a month (called when budget limit is updated). */
    @Transactional
    public void clearAlertsForMonth(int month, int year) {
        alertRepository.deleteByMonthAndYear(month, year);
    }
}
