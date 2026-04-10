package com.financeadvisor.config;

import com.financeadvisor.patterns.observer.AlertLogger;
import com.financeadvisor.patterns.observer.BudgetMonitor;
import com.financeadvisor.patterns.observer.NotificationObserver;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Application configuration.
 * - Registers Observer pattern observers at startup.
 * - Configures CORS for the frontend.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final BudgetMonitor budgetMonitor;
    private final AlertLogger alertLogger;
    private final NotificationObserver notificationObserver;

    public WebConfig(BudgetMonitor budgetMonitor,
                     AlertLogger alertLogger,
                     NotificationObserver notificationObserver) {
        this.budgetMonitor = budgetMonitor;
        this.alertLogger = alertLogger;
        this.notificationObserver = notificationObserver;
    }

    /** Register all observers with the BudgetMonitor subject on startup. */
    @PostConstruct
    public void registerObservers() {
        budgetMonitor.registerObserver(alertLogger);
        budgetMonitor.registerObserver(notificationObserver);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
