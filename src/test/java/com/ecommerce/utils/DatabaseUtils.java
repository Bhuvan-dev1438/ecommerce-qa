package com.ecommerce.utils;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseUtils {
    private Connection conn;

    public DatabaseUtils() {
        try {
            String url = "jdbc:mysql://localhost:3306/ecommerce_checkout_db";
            String username = "root";
            String password = "root123";

            // Load MySQL JDBC Driver (optional for newer versions, but good practice)
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
    }

    public int getProductStock(String sku) {
        try {
            String query = "SELECT stock_qty FROM products WHERE sku=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, sku);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("stock_qty");
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Error getting product stock for SKU: " + sku);
            e.printStackTrace();
        }
        return 0;
    }

    public String getOrderStatus(int orderId) {
        try {
            String query = "SELECT status FROM orders WHERE order_id=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, orderId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String status = rs.getString("status");
                rs.close();
                stmt.close();
                return status;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Error getting order status for order ID: " + orderId);
            e.printStackTrace();
        }
        return null;
    }

    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection!");
            e.printStackTrace();
        }
    }
}