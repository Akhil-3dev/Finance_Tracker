package com.financeapp.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // 3306 is the standard port for MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/finance_db";
    private static final String USER = "root";
    private static final String PASS = "Akhil@123"; // Use your actual MySQL password here

    public static Connection getConnection() throws SQLException {
        try {
            // This loads the driver from the .jar file in your lib folder
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check if MySQL Server is running.");
            throw e;
        }
    }
}