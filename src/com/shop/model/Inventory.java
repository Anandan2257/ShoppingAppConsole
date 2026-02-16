package com.shop.model;

public class Inventory {
    private int productId;
    private String productName;
    private int totalStock;
    private int availableStock;

    public Inventory(int productId, String productName,int totalStock,int availableStock) {
        this.productId = productId;
        this.availableStock = availableStock;
        this.productName = productName;
        this.totalStock = totalStock;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getAvailableStock() {
        return availableStock;
    }

    public void setAvailableStock(int availableStock) {
        this.availableStock = availableStock;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getTotalStock() {
        return totalStock;
    }

    public void setTotalStock(int totalStock) {
        this.totalStock = totalStock;
    }
}
