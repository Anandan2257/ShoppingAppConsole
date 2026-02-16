package com.shop.service;

import com.shop.view.ProductView;

public class ProductService {
    private final ProductView view = new ProductView();

    public void showProducts() throws Exception {
        view.listProducts();
    }
}
