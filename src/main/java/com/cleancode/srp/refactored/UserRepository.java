package com.cleancode.srp.refactored;

public class UserRepository {

    public void save(User user) {
        System.out.println("INSERT INTO users VALUES ('" + 
            user.getName() + "', '" + user.getEmail() + "')");
    }
}
