package com.financeadvisor.repository;

import com.financeadvisor.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA repository for Alert entities.
 */
@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {

    /** Find all alerts for a given month and year. */
    List<Alert> findByMonthAndYear(Integer month, Integer year);

    /** Delete all alerts for a given month and year (used when budget is updated). */
    void deleteByMonthAndYear(Integer month, Integer year);
}
