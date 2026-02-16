package com.shop.view;

import com.shop.model.OrderItem;
import java.util.*;

public class OrderItemView {
    public void addView(List<OrderItem> item){
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-30s %-8s %-12s %-12s%n",
                "PRODUCT", "QTY", "PRICE", "TOTAL");
        System.out.println("--------------------------------------------------------------------------");

        for(OrderItem o : item){
            System.out.printf("%-30s %-8d ₹%-11.2f ₹%-11.2f%n",
                    o.getProductName(),
                    o.getQuantity(),
                    o.getPrice(),
                    o.getTotal()
            );
        }
        System.out.println("--------------------------------------------------------------------------");
    }
}
