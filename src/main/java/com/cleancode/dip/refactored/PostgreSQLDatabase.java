package com.cleancode.dip.refactored;

public class PostgreSQLDatabase implements Database {

    @Override
    public void save(String data) {
        System.out.println("Saving to PostgreSQL: " + data);
    }
}
