package com.cleancode.dip.violation;

/**
 * VIOLATION: This violates Dependency Inversion Principle
 * High-level module (OrderService) depends on low-level module (MySQLDatabase)
 * 
 * EXERCISE: Introduce an abstraction between them
 */
public class MySQLDatabase {

    public void save(String data) {
        System.out.println("Saving to MySQL: " + data);
    }
}
