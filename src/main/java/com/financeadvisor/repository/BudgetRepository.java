package com.financeadvisor.repository;

import com.financeadvisor.model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for Budget entities.
 */
@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {

    /** Find the budget set for a specific month and year. */
    Optional<Budget> findByMonthAndYear(Integer month, Integer year);
}
