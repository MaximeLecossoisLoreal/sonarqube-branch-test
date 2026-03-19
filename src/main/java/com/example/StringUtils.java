package com.example;

import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class StringUtils {

    // Bug: empty method body (code smell)
    public void doSomething() {
    }

    // Bug: hardcoded password (security hotspot)
    private static final String DB_PASSWORD = "admin123";

    // Bug: potential null pointer dereference
    public int getLength(String input) {
        return input.length();
    }

    // Bug: SQL injection vulnerability
    public void executeQuery(String userInput) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", DB_PASSWORD);
        Statement stmt = conn.createStatement();
        stmt.execute("SELECT * FROM users WHERE name = '" + userInput + "'"); // NOSONAR - intentional for testing
    }

    // Bug: TODO comment (code smell)
    // TODO: implement proper validation
    public boolean isValid(String value) {
        return value != null;
    }

    // Bug: cognitive complexity
    public String classify(int score) {
        if (score >= 90) {
            if (score >= 95) {
                if (score == 100) {
                    return "perfect";
                } else {
                    return "excellent";
                }
            } else {
                return "great";
            }
        } else if (score >= 80) {
            return "good";
        } else if (score >= 70) {
            return "average";
        } else if (score >= 60) {
            return "below average";
        } else {
            return "failing";
        }
    }

    // Bug: unused private method (dead code)
    private String unused() {
        return "this method is never called";
    }
}
