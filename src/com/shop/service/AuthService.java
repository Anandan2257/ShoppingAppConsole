package com.shop.service;

import com.shop.dao.UserDAO;
import com.shop.model.User;

public class AuthService {

    private final UserDAO dao = new UserDAO();

    public User login(String email, String password) throws Exception {
        return dao.login(email, password);
    }

    public User signup(String username, String email, String password,String role) throws Exception {
        if (dao.emailExists(email)) {
            return null;
        }
        return dao.signup(username, email, password,role);
    }
}
