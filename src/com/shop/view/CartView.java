package com.shop.view;
import com.shop.model.Cart;
import java.util.List;

public class CartView {
    public void viewCart(List<Cart> carts){
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-10s %-25s %-10s %-12s%n",
                "PRODUCT ID", "PRODUCT NAME", "QTY", "TOTAL");
        System.out.println("----------------------------------------------------------------");

        double grandTotal = 0;
        for(Cart c : carts){
            System.out.printf("%-10d %-25s %-10d ₹%-11.2f%n",
            c.getProductId(),
            c.getProductName(),
            c.getQuantity(),
            c.getTotal());
            grandTotal += c.getTotal();
        }
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-48s ₹%-11.2f%n", "GRAND TOTAL:", grandTotal);
        System.out.println("----------------------------------------------------------------");
    }
}
