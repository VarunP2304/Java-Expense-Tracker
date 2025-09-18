package com.springboot.varunp.expense_tracker.Repository;

import com.springboot.varunp.expense_tracker.Models.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByClientId(Long clientId);
}
