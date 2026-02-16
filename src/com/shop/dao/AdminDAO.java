package com.shop.dao;

import com.shop.util.DBConnection;
import java.sql.*;

public class AdminDAO {

    public void viewAllUsers() throws Exception {

        String sql = "SELECT user_id,username,email,role FROM users";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("user_id") + " | " +
                                rs.getString("username") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("role")
                );
            }
        }
    }

    public void addProduct(String name,
                           String desc,
                           double price,
                           String category)
            throws Exception {

        String sql =
                "INSERT INTO products(name,description,price,category) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, desc);
            ps.setDouble(3, price);
            ps.setString(4, category);
            ps.executeUpdate();

            System.out.println("Product Added Successfully");
        }
    }

    public void updatePrice(int id, double price)
            throws Exception {

        String sql =
                "UPDATE products SET price=? WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Price Updated");
        }
    }

    public void updateInventory(int id, int total)
            throws Exception {

        String sql =
                "UPDATE inventory SET total_stock=?, available_stock=? WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, total);
            ps.setInt(2, total);
            ps.setInt(3, id);
            ps.executeUpdate();

            System.out.println("Inventory Updated");
        }
    }

    public void viewAllOrders() throws Exception {

        String sql =
                "SELECT * FROM orders";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("order_id") + " | " +
                                rs.getInt("user_id") + " | " +
                                rs.getDouble("total_amount") + " | " +
                                rs.getTimestamp("order_date")
                );
            }
        }
    }
}
