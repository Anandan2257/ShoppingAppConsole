package com.shop.dao;

import com.shop.model.Product;
import com.shop.util.DBConnection;

import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

public class ProductDAO {

    public List<Product> getAllProducts() throws Exception {

        List<Product> products = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT product_id, name, price FROM products WHERE status='ACTIVE'";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            int id = rs.getInt("product_id");
            String name = rs.getString("name");
            BigDecimal price = rs.getBigDecimal("price");

            Product product = new Product(id, name, price);
            products.add(product);
        }

        rs.close();
        ps.close();
        con.close();

        return products;
    }
}
