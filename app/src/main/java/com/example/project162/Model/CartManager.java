package com.example.project162.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CartManager implements Serializable {

    private static CartManager instance;
    private List<CartItem> cartItems;

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }
    ///
    public static synchronized void resetInstance() {
        instance = null;
    }

    public void addOrUpdateCartItem(Foods food , int quantuty) {
        // Kiểm tra xem món ăn đã có trong giỏ hàng chưa
        for (CartItem item : cartItems) {
            if (item.getFood().getId() == food.getId()) {
                // Nếu đã có, tăng số lượng lên
                item.setQuantity(item.getQuantity() + quantuty);
                return;
            }
        }
        // Nếu chưa có, thêm món ăn vào giỏ hàng với số lượng là 1
        cartItems.add(new CartItem(food, quantuty));
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void clearCart() {
        cartItems.clear();
    }

}

