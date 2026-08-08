package com.financeapp.dao;

import com.financeapp.model.Transaction;
import com.financeapp.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // 1. Method to SAVE a transaction to MySQL
    public void addTransaction(Transaction t) {
        String sql = "INSERT INTO transactions (amount, category, type, date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, t.getAmount());
            pstmt.setString(2, t.getCategory());
            pstmt.setString(3, t.getType());
            pstmt.setDate(4, Date.valueOf(t.getDate())); // Converts LocalDate to SQL Date

            pstmt.executeUpdate();
            System.out.println("Success: Transaction saved to Database!");
        } catch (SQLException e) {
            System.out.println("Error saving transaction!");
            e.printStackTrace();
        }
    }

    // 2. Method to FETCH all transactions from MySQL
    public List<Transaction> getAllTransactions() {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions";

        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Transaction t = new Transaction(
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getString("type"),
                        rs.getDate("date").toLocalDate());
                list.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteAllTransactions() {
        String sql = "TRUNCATE TABLE transactions";
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Database Cleared Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}