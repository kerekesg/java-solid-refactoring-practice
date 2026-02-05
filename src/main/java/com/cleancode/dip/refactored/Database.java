package com.cleancode.dip.refactored;

/**
 * REFACTORED: High-level and low-level modules depend on abstraction
 * Easy to swap database implementations without changing OrderService
 */
public interface Database {
    void save(String data);
}
