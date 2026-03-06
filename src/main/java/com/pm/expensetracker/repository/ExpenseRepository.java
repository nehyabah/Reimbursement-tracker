package com.pm.expensetracker.repository;

import com.pm.expensetracker.model.Expense;
import com.pm.expensetracker.model.ExpenseStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findUserById(Long userId);

    List<Expense> findByCategoryId(Long categoryId);

    List<Expense> findByStatus(ExpenseStatus status);

    List<Expense> findByUserIdAndDateBetween(
            Long userId, LocalDate startDate, LocalDate endDate);

    List<Expense> findByUserIdAndStatus(Long userId, ExpenseStatus status);
}
