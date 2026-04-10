package com.financeadvisor.repository;

import com.financeadvisor.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA repository for Transaction entities.
 * Abstraction — hides persistence implementation behind interface.
 * Uses JPQL MONTH()/YEAR() since LocalDate is a basic (non-joinable) field.
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /** Find all transactions for a given month and year. */
    @Query("SELECT t FROM Transaction t WHERE MONTH(t.date) = :month AND YEAR(t.date) = :year")
    List<Transaction> findByMonthAndYear(@Param("month") int month, @Param("year") int year);

    /** Find transactions by type (INCOME / EXPENSE) for a given month and year. */
    @Query("SELECT t FROM Transaction t WHERE t.type = :type AND MONTH(t.date) = :month AND YEAR(t.date) = :year")
    List<Transaction> findByTypeAndMonthAndYear(@Param("type") String type, @Param("month") int month, @Param("year") int year);
}
