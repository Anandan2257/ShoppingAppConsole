package com.shop.model;

public class Wishlist {
    private int userId;
    private int productId;
    private String productName;
    private double price;

    public Wishlist(int userId, int productId,String productName,double price) {
        this.userId = userId;
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
