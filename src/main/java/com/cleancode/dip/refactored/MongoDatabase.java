package com.cleancode.dip.refactored;

public class MongoDatabase implements Database {

    @Override
    public void save(String data) {
        System.out.println("Saving to MongoDB: " + data);
    }
}
