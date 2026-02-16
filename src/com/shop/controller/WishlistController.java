package com.shop.controller;

import com.shop.service.WishlistService;
import com.shop.util.Session;
import java.util.Scanner;

public class WishlistController {
    private final WishlistService service = new WishlistService();

    public void add() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Product ID: ");
        int pid = sc.nextInt();
        service.add(Session.getUser().getUserId(), pid);
        System.out.println("Added to wishlist");
        System.out.println("-------------------------------------------------------------------------------------------");
    }

    public void view() throws Exception {
        service.view(Session.getUser().getUserId());
    }

}
