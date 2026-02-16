package com.shop.dao;

import com.shop.model.Inventory;
import com.shop.util.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class InventoryDAO {
    public List<Inventory> viewInventory() throws Exception {
        List<Inventory> inventoryList = new ArrayList<>();
        String sql = """
            SELECT p.product_id,
                   p.name,
                   i.total_stock,
                   i.available_stock,
                   i.reserved_stock
            FROM inventory i
            JOIN products p ON i.product_id = p.product_id
            """;

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
              int id = rs.getInt("product_id");
              String name = rs.getString("name");
              int stock = rs.getInt("total_stock");
              int available = rs.getInt("available_stock");

              Inventory inventory = new Inventory(id,name,stock,available);
              inventoryList.add(inventory);
        }
        rs.close();
        st.close();
        con.close();

        return inventoryList;
    }
}
