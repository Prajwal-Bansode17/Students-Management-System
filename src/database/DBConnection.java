package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:sqlite:database/student_management.db";

    public static Connection getConnection() {

        try {

            Connection conn = DriverManager.getConnection(URL);

            System.out.println("Database Connected Successfully!");

            return conn;

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace(); // Keep this for debugging
        }

            return null;
        }
    }
