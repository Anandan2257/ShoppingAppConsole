package com.shop.controller;

import com.shop.service.CartService;
import com.shop.util.Session;
import java.util.Scanner;

public class CartController {
    private final CartService service = new CartService();

    public void add() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Product ID: ");
        int pid = sc.nextInt();
        System.out.print("Qty: ");
        int qty = sc.nextInt();

        service.add(Session.getUser().getUserId(), pid, qty);
        System.out.println("Added to cart");
        System.out.println("-------------------------------------------------------------------------------------------");
    }

    public void view() throws Exception {
        service.viewCart(Session.getUser().getUserId());
    }
}
