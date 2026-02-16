package com.shop.dao;

import com.shop.model.Order;
import com.shop.util.DBConnection;
import java.sql.*;
import java.util.*;

public class OrderDAO {
    public void placeOrder(int userId) throws Exception {

        Connection con = DBConnection.getConnection();
        con.setAutoCommit(false);

        try {

            // 1️⃣ Create Order
            String orderSql = "INSERT INTO orders (user_id, total_amount) VALUES (?, ?)";
            PreparedStatement orderPs =
                    con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

            orderPs.setInt(1, userId);
            orderPs.setDouble(2, 0);
            orderPs.executeUpdate();

            ResultSet orderRs = orderPs.getGeneratedKeys();
            orderRs.next();
            int orderId = orderRs.getInt(1);

            // 2️⃣ Get cart items
            String cartSql = """
            SELECT c.product_id, c.quantity, p.price
            FROM cart c
            JOIN products p ON c.product_id = p.product_id
            WHERE c.user_id = ?
        """;

            PreparedStatement cartPs = con.prepareStatement(cartSql);
            cartPs.setInt(1, userId);
            ResultSet cartRs = cartPs.executeQuery();

            double totalAmount = 0;

            // 3️⃣ Insert order items
            String orderItemSql = """
            INSERT INTO order_items
            (order_id, product_id, quantity, price_at_purchase)
            VALUES (?, ?, ?, ?)
        """;

            PreparedStatement orderItemPs = con.prepareStatement(orderItemSql);

            while (cartRs.next()) {

                int productId = cartRs.getInt("product_id");
                int qty = cartRs.getInt("quantity");
                double price = cartRs.getDouble("price");

                totalAmount += qty * price;

                orderItemPs.setInt(1, orderId);
                orderItemPs.setInt(2, productId);
                orderItemPs.setInt(3, qty);
                orderItemPs.setDouble(4, price);
                orderItemPs.executeUpdate();
            }

            // 4️⃣ Update order total
            String updateOrder =
                    "UPDATE orders SET total_amount = ? WHERE order_id = ?";
            PreparedStatement updatePs = con.prepareStatement(updateOrder);
            updatePs.setDouble(1, totalAmount);
            updatePs.setInt(2, orderId);
            updatePs.executeUpdate();

            // 5️⃣ Clear cart
            PreparedStatement clearCart =
                    con.prepareStatement("DELETE FROM cart WHERE user_id = ?");
            clearCart.setInt(1, userId);
            clearCart.executeUpdate();

            con.commit();

            System.out.println("Order placed successfully.");
            System.out.println("Total Amount: ₹" + totalAmount);
            System.out.println("-------------------------------------------------------------------------------------------");

        } catch (Exception e) {
            con.rollback();
            throw e;
        }
    }

    public List<Order> viewOrderSummary(int userId) throws Exception {
        List<Order> orders = new ArrayList<>();

        String sql = """
        SELECT p.name, p.price, c.quantity,
               (p.price * c.quantity) AS total
        FROM cart c
        JOIN products p ON c.product_id = p.product_id
        WHERE c.user_id = ?
        """;

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            String name = rs.getString("name");
            int quantity = rs.getInt("quantity");
            double total = rs.getDouble("total");
            Order order = new Order(userId,name,quantity,total);
            orders.add(order);
        }
        rs.close();
        ps.close();
        con.close();
        return orders;
    }

}
