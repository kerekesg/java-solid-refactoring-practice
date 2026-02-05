package com.cleancode.dip.refactored;

public class OrderService {
    private final Database database;

    // Dependency injection through constructor
    public OrderService(Database database) {
        this.database = database;
    }

    public void processOrder(String order) {
        System.out.println("Processing order: " + order);
        database.save(order);
    }

    public static void main(String[] args) {
        // Easy to switch between different database implementations
        System.out.println("Using MySQL:");
        OrderService mysqlService = new OrderService(new MySQLDatabase());
        mysqlService.processOrder("Order #12345");

        System.out.println("\nUsing PostgreSQL:");
        OrderService postgresService = new OrderService(new PostgreSQLDatabase());
        postgresService.processOrder("Order #67890");

        System.out.println("\nUsing MongoDB:");
        OrderService mongoService = new OrderService(new MongoDatabase());
        mongoService.processOrder("Order #11111");
    }
}
