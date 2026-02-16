package com.shop.service;

import com.shop.dao.OrderItemDAO;
import com.shop.model.OrderItem;
import com.shop.view.OrderItemView;

import java.util.*;

public class OrderItemService {

    private final OrderItemDAO dao = new OrderItemDAO();
    private final OrderItemView view = new OrderItemView();

    public void viewOrderItemsByUser(int userId) throws Exception {
        List<OrderItem> item = dao.viewOrderItemsByUser(userId);
        view.addView(item);
    }
}
