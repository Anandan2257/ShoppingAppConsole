package com.shop.view;
import com.shop.model.Wishlist;
import java.util.List;

public class WishlistView {
    public void wishlist(List<Wishlist> lists){
        System.out.println("----------------------------------------------------");
        System.out.printf("%-15s %-25s %-10s%n",
                "PRODUCT ID", "PRODUCT NAME", "PRICE");
        System.out.println("----------------------------------------------------");

        for(Wishlist l : lists)
            System.out.printf("%-15d %-25s ₹%-9.2f%n",
                    l.getProductId(),
                    l.getProductName(),
                    l.getPrice()
            );
        System.out.println("----------------------------------------------------");
    }
}
