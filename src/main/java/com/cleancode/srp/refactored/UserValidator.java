package com.cleancode.srp.refactored;

public class UserValidator {

    public void validate(User user) {
        if (user.getName() == null || user.getName().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (!user.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
    }
}
