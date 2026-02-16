package com.shop.service;

import com.shop.dao.CartDAO;
import com.shop.view.CartView;
import com.shop.model.Cart;

import java.util.List;

public class CartService {

    private final CartDAO dao = new CartDAO();
    private final CartView view = new CartView();

    public void add(int userId, int productId, int qty) throws Exception {
        dao.addToCart(userId, productId, qty);
        System.out.println("Product added to cart successfully.");
    }

    public void viewCart(int userId) throws Exception {
        List<Cart> carts = dao.getCartItem(userId);
        view.viewCart(carts);
    }
}
