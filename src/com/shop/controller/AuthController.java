package com.shop.controller;

import com.shop.model.User;
import com.shop.service.AuthService;
import com.shop.util.Session;

import java.util.Scanner;

public class AuthController {

    private final AuthService service = new AuthService();

    public void login() throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Password: ");
        String password = sc.next();

        User user = service.login(email, password);
        if (user != null) {
            Session.setUser(user);
            System.out.println("Login successful");
        } else {
            System.out.println("Invalid email or password");
        }
    }

    public void signup() throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Username: ");
        String username = sc.next();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Password: ");
        String password = sc.next();
        System.out.print("Role: ");
        String role = sc.next();
        User user = service.signup(username, email, password,role);
        if (user == null) {
            System.out.println("Email already exists");
        } else {
            Session.setUser(user);
            System.out.println("Signup successful. Logged in as " + user.getUsername());
        }
    }
}
