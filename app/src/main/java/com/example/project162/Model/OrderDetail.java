package com.example.project162.Model;

import java.io.Serializable;

public class OrderDetail implements Serializable {
    private int id;
    private int orderId;
    private int foodId;
    private int quantity;
    private double price;

    public OrderDetail(int orderId, int foodId, int quantity, double price) {
        this.orderId = orderId;
        this.foodId = foodId;
        this.quantity = quantity;
        this.price = price;
    }
    public OrderDetail() {

    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getFoodId() { return foodId; }
    public void setFoodId(int foodId) { this.foodId = foodId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public OrderDetail createOrderDetail(int orderId, CartItem cartItem) {
        int foodId = cartItem.getFood().getId(); // Assume getId() returns the food ID
        int quantity = cartItem.getQuantity();
        double price = cartItem.getFood().getPrice(); // Assuming getPrice() returns the food price
        OrderDetail orderDetail = new OrderDetail(orderId, foodId, quantity, price);
        return orderDetail;
    }



}

