package com.travis;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/javatest";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public static Connection connect(){
        try {
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            return con;
        } catch (Exception e) {
            System.out.println("Database Connection Failed:");
            return null;
        }
    }
}
