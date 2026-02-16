package com.shop.model;

public class Order {
    private int orderId;
    private String orderName;
    private int quantity;
    private double totalAmount;

    public Order(int orderId,String orderName,int quantity,double totalAmount) {
        this.orderId = orderId;
        this.orderName = orderName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
