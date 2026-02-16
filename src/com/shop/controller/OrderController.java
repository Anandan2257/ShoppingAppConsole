package com.shop.controller;

import com.shop.service.OrderService;
import com.shop.util.Session;

public class OrderController {
    private final OrderService service = new OrderService();

    public void place() throws Exception {
        service.place(Session.getUser().getUserId());
    }

    public void viewSummary() throws Exception {
        service.viewSummary(Session.getUser().getUserId());
    }

}
