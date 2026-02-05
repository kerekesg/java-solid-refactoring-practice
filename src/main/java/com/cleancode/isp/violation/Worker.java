package com.cleancode.isp.violation;

/**
 * VIOLATION: This interface violates Interface Segregation Principle
 * Not all implementations need all methods (robot doesn't eat or sleep)
 * 
 * EXERCISE: Split into smaller, more focused interfaces
 */
public interface Worker {
    void work();
    void eat();
    void sleep();
}
