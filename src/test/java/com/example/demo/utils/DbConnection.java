package com.example.demo.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DbConnection {
    private static Connection connection = null;
    private static final String username = ConfigLoader.get("username");
    private static final String password = ConfigLoader.get("password");
    private static final String URL = ConfigLoader.get("dbHost");

    private static Connection getConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }

        connection = DriverManager.getConnection(URL, username, password);
        return connection;
    }

    public static void closeDatabaseConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        connection = null;
    }

    private static ResultSet executeSelect(String queryString) {
        try {
            Statement stm = connection.createStatement();
            return stm.executeQuery(queryString);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
            return null;
        }
    }

    private static void executeUpdate(String queryString) {
        try {
            Statement stm = connection.createStatement();
            stm.execute(queryString);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static String getValueDatabase(String queryTable, String ColumnName) {
        String result = null;
        try (Connection conn = getConnection();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(queryTable)) {

            if (rs.next()) {
                result = rs.getString(ColumnName);
            }

        } catch (SQLException e) {
            System.err.println("Error executing query: " + e.getMessage());

        } finally {
            closeDatabaseConnection();
        }

        return result != null ? result.trim() : null;
    }

    public static void updateValueDatabase(String updateQuery) {
        try (Connection conn = getConnection();
             Statement stm = conn.createStatement()) {

            stm.execute(updateQuery);
            System.out.println("SQL Server Query has been updated");

        } catch (SQLException e) {
            System.err.println("Error executing update: " + e.getMessage());
        } finally {
            closeDatabaseConnection();
        }
    }

    public static List<String> getOneColumnDatabase(String query, String columnName) {
        List<String> columnData = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Object data = rs.getObject(columnName);
                if (data != null) {
                    columnData.add(data.toString().trim());
                } else {
                    columnData.add(null);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error executing query: " + e.getMessage());
        }

        return columnData;
    }
}
