package com.shop.controller;

import com.shop.service.AdminService;
import java.util.Scanner;

public class AdminController {

    private final AdminService service = new AdminService();
    private final Scanner sc = new Scanner(System.in);

    public void viewAllUsers() throws Exception {
        service.viewAllUsers();
    }

    public void viewAllOrders() throws Exception {
        service.viewAllOrders();
    }

    public void addProduct() throws Exception {

        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Description: ");
        String desc = sc.next();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Category: ");
        String cat = sc.next();

        service.addProduct(name, desc, price, cat);
    }

    public void updateProductPrice() throws Exception {

        System.out.print("Product ID: ");
        int id = sc.nextInt();

        System.out.print("New Price: ");
        double price = sc.nextDouble();

        service.updatePrice(id, price);
    }

    public void updateInventory() throws Exception {

        System.out.print("Product ID: ");
        int id = sc.nextInt();

        System.out.print("Total Stock: ");
        int total = sc.nextInt();

        service.updateInventory(id, total);
    }
}
