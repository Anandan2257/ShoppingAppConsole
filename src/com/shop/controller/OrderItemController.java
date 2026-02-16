package com.shop.controller;

import com.shop.service.OrderItemService;
import com.shop.util.Session;

import java.util.Scanner;

public class OrderItemController {

    private final OrderItemService service = new OrderItemService();

    public void viewMyOrders() throws Exception {
        service.viewOrderItemsByUser(Session.getUser().getUserId());
    }
}
