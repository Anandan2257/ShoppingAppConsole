package com.shop.view;

import com.shop.dao.InventoryDAO;
import com.shop.model.Inventory;
import java.util.*;

public class InventoryView {
    public void inventoryList() throws Exception {
        InventoryDAO dao = new InventoryDAO();
        List<Inventory> list = dao.viewInventory();
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-8s %-25s %-10s %-12s%n",
                "ID", "PRODUCT", "TOTAL", "AVAILABLE");
        System.out.println("--------------------------------------------------------------------------");

        for(Inventory i : list){
            System.out.printf("%-8d %-25s %-10d %-12d%n",
                    i.getProductId(),
                    i.getProductName(),
                    i.getTotalStock(),
                    i.getAvailableStock()
            );
        }
        System.out.println("--------------------------------------------------------------------------");
    }
}
