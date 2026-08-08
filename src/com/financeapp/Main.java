package com.financeapp;

import com.financeapp.service.FinanceService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FinanceService service = new FinanceService();

        while (true) {
            System.out.println("\n--- PERSONAL FINANCE TRACKER (SQL) ---");
            System.out.println("1. Add Transaction");
            System.out.println("2. Set Monthly Budget");
            System.out.println("3. View History & Status");
            System.out.println("4. Exit");
            System.out.println("5. Clear All Data");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Amount: ");
                double amt = sc.nextDouble();
                sc.nextLine(); // Clear buffer
                // --- NEW VALIDATION LOOP ---
                String type = "";  
                while (true) {
                    System.out.print("Type (Income/Expense): ");
                    type = sc.nextLine().trim();
                    if (type.equalsIgnoreCase("Income") || type.equalsIgnoreCase("Expense")) {
                        break; // Correct input, exit loop
                    }
                    System.out.println("❌ Invalid! You must type 'Income' or 'Expense'.");
                }
                System.out.print("Category: ");
                String cat = sc.nextLine().trim();
                // --- INSUFFICIENT FUNDS CHECK ---
                if (type.equalsIgnoreCase("Expense")) {
                    double currentBalance = service.getNetBalance();
                    double totalSpent = service.getTotalExpenses();
                    double limit = service.getBudgetLimit();
                    // 1. Hard Block: No money in the bank
                    if (amt > currentBalance) {
                        System.out.println("❌ TRANSACTION REJECTED: Insufficient Funds!");
                        System.out.println("Your Account: $" + currentBalance + " | Attempted: $" + amt);
                        continue;
                    }
                    // 2. Soft Warning: Over the monthly budget goal
                    if (limit > 0 && (totalSpent + amt) > limit) {
                        System.out.println("⚠️ BUDGET ALERT: This will put you $" + ((totalSpent + amt) - limit) + " over your limit.");
                        System.out.print("Proceed anyway? (Y/N): ");
                        if (!sc.next().equalsIgnoreCase("Y")) {
                            System.out.println("Transaction cancelled.");
                            continue;
                        }
                    }
                }
                service.addTransaction(amt, cat, type);
                System.out.println("Success: Transaction saved!");
            } else if (choice == 2) {
                System.out.print("Enter your monthly budget limit: ");
                double limit = sc.nextDouble();
                service.setBudgetLimit(limit);
                System.out.println("Budget limit saved!");
            } else if (choice == 3) {
                System.out.println("\n--- HISTORY ---");
                // Prints each row from the database
                service.getHistory().forEach(System.out::println);
                System.out.println("--------------------------------------");
                System.out.println("Net Balance: $" + service.getNetBalance());
                System.out.println(service.checkBudgetStatus());
            } else if (choice == 4) {
                System.out.println("Goodbye See You Soon!");
                break;
            }
            // ... inside your switch or if/else logic ...
            else if (choice == 5) {
                System.out.print("Are you sure? This will delete everything! (Y/N): ");
                String confirm = sc.next();
                if (confirm.equalsIgnoreCase("Y")) {
                    service.clearAllData();
                }
            }
        }
        sc.close();
    }
}