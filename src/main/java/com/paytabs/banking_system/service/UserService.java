package com.paytabs.banking_system.service;

import com.paytabs.banking_system.model.User;
import com.paytabs.banking_system.model.UserRole;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final Map<String, User> users = new ConcurrentHashMap<>();

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public UserService() {

        // Create Super Admin
        User admin = new User(
                "1",
                "admin",
                passwordEncoder.encode("admin123"),
                UserRole.ADMIN
        );

        // Create Customer
        User customer = new User(
                "2",
                "customer",
                passwordEncoder.encode("customer123"),
                UserRole.CUSTOMER
        );

        users.put(admin.getUsername(), admin);
        users.put(customer.getUsername(), customer);
    }

    public User authenticate(String username, String password) {

        User user = users.get(username);

        if (user != null &&
                passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }

        return null;
    }

    public User findUser(String username) {
        return users.get(username);
    }
}