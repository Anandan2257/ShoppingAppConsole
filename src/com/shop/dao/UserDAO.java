package com.shop.dao;

import com.shop.model.User;
import com.shop.util.DBConnection;

import java.sql.*;

public class UserDAO {

    public boolean emailExists(String email) throws Exception {
        String sql = "SELECT user_id FROM users WHERE email=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public User login(String email, String password) throws Exception {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new User(
                    rs.getInt("user_id"),
                    rs.getString("username"),
                    rs.getString("email"),
                    rs.getString("role")
            );
        }
        return null;
    }

    public User signup(String username, String email, String password,String role) throws Exception {
        String sql = "INSERT INTO users (username, email, password,role) VALUES (?, ?, ?,?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, username);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.setString(4,role);
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        rs.next();

        return new User(rs.getInt(1), username, email,role);
    }
}
