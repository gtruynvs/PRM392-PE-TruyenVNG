package com.example.pe_prm_1.model;

import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

/**
 * CartItem model class for Firestore database
 * This class represents an item in a user's shopping cart
 */
public class CartItem {
    
    private String cartItemId;
    private String userId;        // User who owns this cart item
    private String productId;     // Reference to the product
    private int quantity;
    
    @ServerTimestamp
    private Date addedAt;

    // Empty constructor required for Firestore
    public CartItem() {
    }

    // Constructor with parameters
    public CartItem(String userId, String productId, int quantity) {
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    // Getters and Setters
    public String getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(String cartItemId) {
        this.cartItemId = cartItemId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Date getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(Date addedAt) {
        this.addedAt = addedAt;
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "cartItemId='" + cartItemId + '\'' +
                ", userId='" + userId + '\'' +
                ", productId='" + productId + '\'' +
                ", quantity=" + quantity +
                ", addedAt=" + addedAt +
                '}';
    }
}

