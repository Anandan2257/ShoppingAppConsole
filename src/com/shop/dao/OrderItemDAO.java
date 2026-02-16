package com.shop.dao;

import com.shop.model.OrderItem;
import com.shop.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class OrderItemDAO {
    public List<OrderItem> viewOrderItemsByUser(int userId) throws Exception {
        List<OrderItem> items = new ArrayList<>();
        String sql = """
            SELECT o.order_id,
                   p.name AS product_name,
                   oi.quantity,
                   oi.price_at_purchase,
                   (oi.quantity * oi.price_at_purchase) AS total
            FROM order_items oi
            JOIN orders o ON oi.order_id = o.order_id
            JOIN products p ON oi.product_id = p.product_id
            WHERE o.user_id = ?
            ORDER BY o.order_id
            """;

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            String name = rs.getString("product_name");
            int quantity = rs.getInt("quantity");
            double price = rs.getDouble("price_at_purchase");
            double total = rs.getDouble("total");

            OrderItem item = new OrderItem(userId,name,quantity,price,total);
            items.add(item);
        }

        rs.close();
        ps.close();
        con.close();

        return items;
    }
}
