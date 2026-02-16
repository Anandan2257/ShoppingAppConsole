package com.shop.service;

import com.shop.dao.OrderDAO;
import com.shop.model.Order;
import com.shop.view.OrderView;

import java.util.*;

public class OrderService {
    private final OrderDAO dao = new OrderDAO();
    private final OrderView view = new OrderView();

    public void place(int userId) throws Exception {
        dao.placeOrder(userId);
    }

    public void viewSummary(int userId) throws Exception {
        List<Order> order = dao.viewOrderSummary(userId);
        view.addView(order);
    }
}
