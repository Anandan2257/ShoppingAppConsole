package com.shop.service;

import com.shop.dao.AdminDAO;

public class AdminService {

    private final AdminDAO dao = new AdminDAO();

    public void viewAllUsers() throws Exception {
        dao.viewAllUsers();
    }

    public void viewAllOrders() throws Exception {
        dao.viewAllOrders();
    }

    public void addProduct(String name,
                           String desc,
                           double price,
                           String category)
            throws Exception {

        dao.addProduct(name, desc, price, category);
    }

    public void updatePrice(int id, double price)
            throws Exception {

        dao.updatePrice(id, price);
    }

    public void updateInventory(int id, int total)
            throws Exception {

        dao.updateInventory(id, total);
    }
}
