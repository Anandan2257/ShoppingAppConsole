package com.shop.controller;

import com.shop.service.ProductService;

public class ProductController {
    private final ProductService service = new ProductService();

    public void showProducts() throws Exception {
        service.showProducts();
    }

}
