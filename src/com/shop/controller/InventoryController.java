package com.shop.controller;

import com.shop.service.InventoryService;

public class InventoryController {

    private final InventoryService service = new InventoryService();

    public void showInventory() throws Exception {
        service.showInventory();
    }
}
