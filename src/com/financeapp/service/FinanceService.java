package com.financeapp.service;

import com.financeapp.dao.TransactionDAO;
import com.financeapp.model.Transaction;
import java.util.List;

public class FinanceService {
    private TransactionDAO transactionDAO = new TransactionDAO();

    // We store the limit here for now (in a real app, you'd save this to a DB table
    // too)
    private double budgetLimit = 0.0;
    // --- ADDED THIS METHOD ---
    public void setBudgetLimit(double limit) {
        this.budgetLimit = limit;
    }

    public double getBudgetLimit() {
        return this.budgetLimit;
    }

    // --- ADDED THIS METHOD ---
    public List<Transaction> getHistory() {
        return transactionDAO.getAllTransactions();
    }

    public void addTransaction(double amount, String category, String type) {
        Transaction t = new Transaction(amount, category, type, java.time.LocalDate.now());
        transactionDAO.addTransaction(t);
    }

    public double getNetBalance() {
        double balance = 0;
        for (Transaction t : transactionDAO.getAllTransactions()) {
            if (t.getType().equalsIgnoreCase("Income")) {
                balance += t.getAmount();
            } else if (t.getType().equalsIgnoreCase("Expense")) { // Use else if
                balance -= t.getAmount();
            }
            // Any typos like "Expensse" will now be ignored in the math!
        }
        return balance;
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Transaction t : transactionDAO.getAllTransactions()) {
            if (t.getType().equalsIgnoreCase("Expense")) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public String checkBudgetStatus() {
        double totalSpent = getTotalExpenses();
        if (budgetLimit <= 0)
            return "Budget: Not Set";

        if (totalSpent > budgetLimit) {
            return "!!! WARNING: Over budget goal by $" + (totalSpent - budgetLimit) + " !!!";
        }
        return "Budget Status: OK ($" + (budgetLimit - totalSpent) + " remaining of your goal)";
    }

    public void clearAllData() {
        transactionDAO.deleteAllTransactions();
    }
}