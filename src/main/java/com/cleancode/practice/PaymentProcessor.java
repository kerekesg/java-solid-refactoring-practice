package com.cleancode.practice;

/**
 * PRACTICE EXERCISE: This class violates MULTIPLE SOLID principles!
 * 
 * Your task:
 * 1. Identify which SOLID principles are violated
 * 2. Refactor this class following SOLID principles
 * 3. Create separate classes with single responsibilities
 * 4. Use dependency injection
 * 5. Make it extensible for new payment methods
 * 
 * Hints:
 * - SRP: Does this class have too many responsibilities?
 * - OCP: What if you need to add a new payment method?
 * - DIP: Is there tight coupling to concrete implementations?
 */
public class PaymentProcessor {

    public void processPayment(String paymentType, double amount, String email, String cardNumber) {
        // Validation
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        // Payment processing based on type
        if (paymentType.equals("CREDIT_CARD")) {
            if (cardNumber == null || cardNumber.length() != 16) {
                throw new IllegalArgumentException("Invalid card number");
            }
            System.out.println("Processing credit card payment: $" + amount);
            System.out.println("Card: " + cardNumber);
        } else if (paymentType.equals("PAYPAL")) {
            System.out.println("Processing PayPal payment: $" + amount);
            System.out.println("PayPal account: " + email);
        } else if (paymentType.equals("BITCOIN")) {
            System.out.println("Processing Bitcoin payment: $" + amount);
        } else {
            throw new IllegalArgumentException("Unknown payment type");
        }

        // Send confirmation email
        System.out.println("Sending email to: " + email);
        System.out.println("Subject: Payment Confirmation");
        System.out.println("Amount: $" + amount);

        // Log transaction
        System.out.println("[LOG] Payment processed: " + paymentType + " - $" + amount);

        // Save to database
        System.out.println("INSERT INTO payments VALUES ('" + paymentType + "', " + amount + ", '" + email + "')");
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.processPayment("CREDIT_CARD", 100.0, "user@example.com", "1234567890123456");

        System.out.println("\n--- Try refactoring this! ---");
    }
}
