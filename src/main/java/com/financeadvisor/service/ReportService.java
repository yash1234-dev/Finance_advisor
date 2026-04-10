package com.financeadvisor.service;

import com.financeadvisor.model.FinancialReport;
import com.financeadvisor.patterns.builder.MonthlyReportBuilder;
import com.financeadvisor.patterns.builder.ReportDirector;
import com.financeadvisor.repository.TransactionRepository;
import org.springframework.stereotype.Service;

/**
 * Service for generating financial reports using the Builder Pattern.
 */
@Service
public class ReportService {

    private final TransactionRepository transactionRepository;

    public ReportService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    /** Generate a monthly report via Builder + Director. */
    public FinancialReport generateMonthlyReport(int month, int year) {
        MonthlyReportBuilder builder = new MonthlyReportBuilder(transactionRepository);
        ReportDirector director = new ReportDirector(builder);
        return director.constructReport(month, year);
    }
}
