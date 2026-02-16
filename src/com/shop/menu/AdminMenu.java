package com.shop.menu;
import com.shop.controller.*;
import java.util.*;
import com.shop.util.Session;

public class AdminMenu {
    public static void showAdminMenu() throws Exception {

        Scanner sc = new Scanner(System.in);

        AdminController admin = new AdminController();

        System.out.println("""
            ===== ADMIN PANEL =====
            1. View All Users
            2. View All Orders
            3. Add Product
            4. Update Product Price
            5. Update Inventory
            6. Logout
            """);

        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> admin.viewAllUsers();
            case 2 -> admin.viewAllOrders();
            case 3 -> admin.addProduct();
            case 4 -> admin.updateProductPrice();
            case 5 -> admin.updateInventory();
            case 6 -> Session.logout();
        }
    }

}
