package com.cleancode.srp.refactored;

public class EmailService {

    public void sendWelcomeEmail(User user) {
        System.out.println("Sending email to: " + user.getEmail());
        System.out.println("Subject: Welcome " + user.getName());
    }
}
