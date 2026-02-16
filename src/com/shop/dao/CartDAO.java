package com.shop.dao;

import com.shop.model.Cart;
import com.shop.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.*;

public class CartDAO {
    public void addToCart(int userId, int productId, int qty) throws Exception {
        String sql = """
        INSERT INTO cart (user_id, product_id, quantity)
        VALUES (?, ?, ?)
        ON DUPLICATE KEY UPDATE quantity = quantity + ?
        """;

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setInt(2, productId);
        ps.setInt(3, qty);
        ps.setInt(4, qty);
        ps.executeUpdate();
    }

    public List<Cart> getCartItem(int userId) throws Exception {
        List<Cart> carts = new ArrayList<>();

        String sql = """
        SELECT p.product_id, p.name, p.price, c.quantity,
               (p.price * c.quantity) AS total
        FROM cart c
        JOIN products p ON c.product_id = p.product_id
        WHERE c.user_id = ?
        """;

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            double total = rs.getDouble("total");
            int id = rs.getInt("product_id");
            String name = rs.getString("name");
            int quantity = rs.getInt("quantity");

            Cart cart = new Cart(userId,id,name,quantity,total);
            carts.add(cart);
        }

        rs.close();
        ps.close();
        con.close();

        return carts;
    }

}
