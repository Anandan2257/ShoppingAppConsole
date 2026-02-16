package com.shop.view;
import com.shop.model.Order;
import java.util.*;

public class OrderView {
    public void addView(List<Order> orderList){
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.printf("%-30s %-10s %-15s%n",
                "PRODUCT", "QTY", "TOTAL");
        System.out.println("-------------------------------------------------------------------------------------------");

        double totalAmount = 0;

        for(Order o : orderList){
            System.out.printf("%-30s %-10d ₹%-14.2f%n",
                    o.getOrderName(),
                    o.getQuantity(),
                    o.getTotalAmount()
            );
            totalAmount += o.getTotalAmount();
        }

        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.printf("%-40s ₹%-14.2f%n", "TOTAL PAYABLE:", totalAmount);
        System.out.println("-------------------------------------------------------------------------------------------");
    }
}
