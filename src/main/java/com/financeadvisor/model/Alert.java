package com.financeadvisor.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity representing a budget alert notification.
 * Created when spending exceeds a threshold or the full budget limit.
 */
@Entity
@Table(name = "alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private String severity; // "WARNING" or "CRITICAL"

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false)
    private Integer month;

    @Column(nullable = false)
    private Integer year;

    // --- Constructors ---

    public Alert() {}

    public Alert(String message, String severity, Integer month, Integer year) {
        this.message = message;
        this.severity = severity;
        this.timestamp = LocalDateTime.now();
        this.month = month;
        this.year = year;
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }
}
