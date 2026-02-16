package com.shop.dao;

import com.shop.model.Wishlist;
import com.shop.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.*;

public class WishlistDAO {
    public void add(int userId, int productId) throws Exception {
        String sql = "INSERT IGNORE INTO wishlist(user_id, product_id) VALUES (?,?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setInt(2, productId);
        ps.executeUpdate();
    }

    public List<Wishlist> getWishlist(int userId) throws Exception {
        List<Wishlist> lists = new ArrayList<>();
        String sql = """
        SELECT p.product_id, p.name, p.price
        FROM wishlist w
        JOIN products p ON w.product_id = p.product_id
        WHERE w.user_id = ?
        """;

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("product_id");
            String name  = rs.getString("name");
            double price = rs.getDouble("price");

            Wishlist list = new Wishlist(userId,id,name,price);
            lists.add(list);
        }

        rs.close();
        ps.close();
        con.close();

        return lists;
    }

}
