package com.shop.menu;
import com.shop.controller.*;
import java.util.*;
import com.shop.util.Session;
public class UserMenu {
    public static void showUserMenu() throws Exception {

        Scanner sc = new Scanner(System.in);

        ProductController product = new ProductController();
        CartController cart = new CartController();
        WishlistController wish = new WishlistController();
        OrderController order = new OrderController();
        OrderItemController orderItem = new OrderItemController();
        InventoryController inventory = new InventoryController();

        System.out.println("""
            1. View Products
            2. Add to Cart
            3. View Cart
            4. Add Wishlist
            5. View Wishlist
            6. View Order Summary
            7. Place Order
            8. View Inventory
            9. View My Orders
            10. Logout
            """);

        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> product.showProducts();
            case 2 -> cart.add();
            case 3 -> cart.view();
            case 4 -> wish.add();
            case 5 -> wish.view();
            case 6 -> order.viewSummary();
            case 7 -> order.place();
            case 8 -> inventory.showInventory();
            case 9 -> orderItem.viewMyOrders();
            case 10 -> Session.logout();
        }
    }

}
