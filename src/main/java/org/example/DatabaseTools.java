package org.example;

import java.sql.*;

public class DatabaseTools {
    public static Connection connect(){
        Connection conn = null;
        try {
            String url = "jdbc:sqlite:database.db";
            conn = DriverManager.getConnection(url);
        }
        catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }
    public static void initDatabase() {
        checkLoginTable();
        checkDataTable();
    }
    public static void checkLoginTable() {
        String sql  = "CREATE TABLE IF NOT EXIST usersTable (\n"
                + " userId TEXT PRIMARY KEY, \n"
                + " login TEXT NOT NULL, \n"
                + " passwordHash TEXT NOT NULL, \n"
                + " firstName TEXT NOT NULL, \n"
                + " lastName TEXT NOT NULL, \n"
                + " surname TEXT NOT NULL, \n"
                + " phoneNumber TEXT NOT NULL, \n"
                + " userRole INTEGER NOT NULL, \n"
                + " isActive INTEGER NOT NULL\n"
                + ");";
        try (Connection conn = DatabaseTools.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void checkDataTable() {
        String sql  = "CREATE TABLE IF NOT EXIST callRecords (\n"
                    + "callId TEXT PRIMARY KEY NOT NULL, \n"
                    + "receiverId TEXT NOT NULL, \n"
                    + "callerId TEXT NOT NULL, \n"
                    + "typeCall TEXT NOT NULL, \n"
                    + "dateCall TEXT NOT NULL, \n"
                    + "timeCall TEXT NOT NULL, \n"
                    + "durationCall TEXT NOT NULL, \n"
                    + "rateCallPerMinute TEXT NOT NULL\n"
                    + ");";
        try (Connection conn = DatabaseTools.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
