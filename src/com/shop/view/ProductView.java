package com.shop.view;
import com.shop.dao.ProductDAO;
import com.shop.model.Product;
import java.util.*;
public class ProductView {
    public void listProducts() throws Exception {
        ProductDAO dao = new ProductDAO();

        List<Product> products = dao.getAllProducts();

        System.out.println("------------------------------------------------");
        System.out.printf("%-5s %-20s %-10s%n", "ID", "NAME", "PRICE");
        System.out.println("------------------------------------------------");

        for (Product p : products) {
            System.out.printf("%-5d %-20s ₹%-10s%n",
                    p.getProductId(),
                    p.getName(),
                    p.getPrice());
        }

        System.out.println("------------------------------------------------");
    }
}
