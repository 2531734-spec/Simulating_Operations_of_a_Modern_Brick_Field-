package com.example.simulating_operations_of_a_modern_brick_field.service;

import com.example.simulating_operations_of_a_modern_brick_field.model.User;
import com.example.simulating_operations_of_a_modern_brick_field.model.UserRole;

import java.util.ArrayList;
import java.util.List;

public class AuthService {

    private final List<User> users = new ArrayList<>();

    // Store currently logged-in user
    private User currentUser = null;

    public AuthService() {

        users.add(new User(1, "Managing Director",
                "director", "1234",
                UserRole.MANAGING_DIRECTOR.name()));

        users.add(new User(2, "Labor Supervisor",
                "labor", "1234",
                UserRole.LABOR_SUPERVISOR.name()));

        users.add(new User(3, "Purchase Officer",
                "purchase", "1234",
                UserRole.PURCHASE_OFFICER.name()));

        users.add(new User(4, "Material Inspector",
                "inspector", "1234",
                UserRole.MATERIAL_INSPECTOR.name()));

        users.add(new User(5, "Delivery Man",
                "delivery", "1234",
                UserRole.DELIVERY_MAN.name()));

        users.add(new User(6, "Security Officer",
                "security", "1234",
                UserRole.SECURITY_OFFICER.name()));

        users.add(new User(7, "Inventory Manager",
                "inventory", "1234",
                UserRole.INVENTORY_MANAGER.name()));

        users.add(new User(8, "Supplier",
                "supplier", "1234",
                UserRole.SUPPLIER.name()));

        users.add(new User(9, "Sales Manager",
                "sales", "1234",
                UserRole.SALES_MANAGER.name()));

        users.add(new User(10, "Customer",
                "customer", "1234",
                UserRole.CUSTOMER.name()));
    }

    // Login
    public User login(String username, String password) {

        currentUser = null;

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                currentUser = user;
                return currentUser;
            }
        }

        return null;
    }

    // Logout
    public void logout() {
        currentUser = null;
    }

    // Get Current User
    public User getCurrentUser() {
        return currentUser;
    }

    // Check Login Status
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    // Check User Role
    public boolean hasRole(String requiredRole) {

        if (currentUser == null) {
            return false;
        }

        return currentUser.getRole().equals(requiredRole);
    }
}
