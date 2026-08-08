package com.financeapp.model;

import java.time.LocalDate;

public class Transaction {
    private double amount;
    private String category;
    private String type; // "Income" or "Expense"
    private LocalDate date;

    // Constructor
    public Transaction(double amount, String category, String type, LocalDate date) {
        this.amount = amount;
        this.category = category;
        this.type = type;
        this.date = date;
    }

    // Getters
    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getType() {
        return type;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("%s | %-10s | %-10s | $%.2f", date, type, category, amount);
    }
}