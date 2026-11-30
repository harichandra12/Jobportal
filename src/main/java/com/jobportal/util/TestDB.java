package com.jobportal.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestDB {
    public static void main(String[] args) throws Exception {
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SHOW TABLES")) {

            System.out.println("Connected: " + !c.isClosed());
            System.out.println("Tables in jobportal:");
            while (rs.next()) {
                System.out.println(" - " + rs.getString(1));
            }
        }
        
        com.jobportal.model.User u = new com.jobportal.model.User();
        u.setName("Test");
        u.setEmail("test@example.com");
        u.setPasswordHash(PasswordUtil.hash("secret123"));
        u.setRole("CANDIDATE");
        new com.jobportal.dao.UserDAO().register(u);
        System.out.println("Found: " + new com.jobportal.dao.UserDAO().findByEmail("test@example.com").getName());
    }
}