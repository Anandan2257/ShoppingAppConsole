package com.shop.service;

import com.shop.view.InventoryView;

public class InventoryService {

    private final InventoryView view = new InventoryView();

    public void showInventory() throws Exception {
        view.inventoryList();
    }
}
