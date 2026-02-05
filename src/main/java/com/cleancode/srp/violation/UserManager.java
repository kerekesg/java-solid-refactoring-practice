package com.cleancode.srp.violation;

/**
 * VIOLATION: This class violates Single Responsibility Principle
 * It handles validation, database operations, email sending, and logging
 * 
 * EXERCISE: Identify all the responsibilities and refactor into separate classes
 */
public class UserManager {

    public void createUser(String name, String email) {
        // Responsibility 1: Validation
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        // Responsibility 2: Database operations
        System.out.println("INSERT INTO users VALUES ('" + name + "', '" + email + "')");

        // Responsibility 3: Email notifications
        System.out.println("Sending email to: " + email);
        System.out.println("Subject: Welcome " + name);

        // Responsibility 4: Logging
        System.out.println("[LOG] User created: " + name);
    }

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        manager.createUser("John Doe", "john@example.com");
    }
}
