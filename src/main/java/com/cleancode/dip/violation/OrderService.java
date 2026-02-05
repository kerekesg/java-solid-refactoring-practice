package com.cleancode.dip.violation;

public class OrderService {
    private MySQLDatabase database = new MySQLDatabase();  // Tight coupling!

    public void processOrder(String order) {
        System.out.println("Processing order: " + order);
        database.save(order);
    }

    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.processOrder("Order #12345");

        // What if we want to switch to PostgreSQL? We have to modify OrderService!
    }
}
