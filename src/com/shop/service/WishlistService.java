package com.shop.service;
import com.shop.dao.WishlistDAO;
import com.shop.model.Wishlist;
import com.shop.view.WishlistView;

import java.util.*;

public class WishlistService {
    private final WishlistDAO dao = new WishlistDAO();
    private final WishlistView view = new WishlistView();

    public void add(int userId, int productId) throws Exception {
        dao.add(userId, productId);
    }

    public void view(int userId) throws Exception {
        List<Wishlist> lists = dao.getWishlist(userId);
        view.wishlist(lists);
    }
}
