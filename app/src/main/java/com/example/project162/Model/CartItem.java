package com.example.project162.Model;

import java.io.Serializable;

public class CartItem implements Serializable {
    private Foods food;
    private int quantity;

    public CartItem(Foods food, int quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    public Foods getFood() {
        return food;
    }

    public void setFood(Foods food) {
        this.food = food;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

