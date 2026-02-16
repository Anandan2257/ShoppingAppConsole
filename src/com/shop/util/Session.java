package com.shop.util;

import com.shop.model.User;

public class Session {
    private static User user;

    public static void setUser(User u) {
        user = u;
    }

    public static User getUser() {
        return user;
    }

    public static boolean isLoggedIn() {
        return user != null;
    }

    public static void logout() {
        user = null;
    }
}
