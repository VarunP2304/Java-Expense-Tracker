package com.springboot.varunp.expense_tracker.Service;

import com.springboot.varunp.expense_tracker.Models.Client;
import com.springboot.varunp.expense_tracker.Models.Expense;
import com.springboot.varunp.expense_tracker.Repository.ClientRepository;
import com.springboot.varunp.expense_tracker.Repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpenseServiceImpl{

    private final ExpenseRepository expenseRepository;
    private final ClientRepository clientRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository, ClientRepository clientRepository){
        this.expenseRepository = expenseRepository;
        this.clientRepository = clientRepository;
    }

    public Expense createExpense(BigDecimal amount, String currency, String title, String desc, Long clientId){
        // 1. Find the parent Client object
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + clientId));

        // 2. Create the new Expense
        Expense newExpense = new Expense();
        newExpense.setAmount(amount);
        newExpense.setCurrency(currency);
        newExpense.setTitle(title);
        newExpense.setDescription(desc);
        newExpense.setTimestampOfExpense(LocalDateTime.now());

        // 3. Link it to its parent Client
        newExpense.setClient(client);

        // 4. Save and return the new Expense
        return expenseRepository.save(newExpense);
    }

    public List<Expense> getExpensesForClient(Long clientId) {
        return expenseRepository.findByClientId(clientId);
    }

    // --- NEW METHOD WE ADDED ---
    public void updateExpense(Expense expense) {
        // If the client object has an ID, JPA's save() performs an update/merge.
        expenseRepository.save(expense);
    }

    public void deleteExpense(Long expenseId) {
        // This is simple, no cascade needed since an expense doesn't own anything
        expenseRepository.deleteById(expenseId);
    }
}