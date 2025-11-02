package com.example.pe_prm_1.model;

/**
 * OrderItem model class for Firestore database
 * This class represents an item within an order
 * Note: This stores a snapshot of product data at the time of order
 */
public class OrderItem {
    
    private String productId;
    private String productName;
    private String productImageUrl;
    private double productPrice;   // Price at time of order
    private int quantity;
    private double itemTotal;      // productPrice * quantity

    // Empty constructor required for Firestore
    public OrderItem() {
    }

    // Constructor with parameters
    public OrderItem(String productId, String productName, String productImageUrl, 
                     double productPrice, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.productImageUrl = productImageUrl;
        this.productPrice = productPrice;
        this.quantity = quantity;
        this.itemTotal = productPrice * quantity;
    }

    // Getters and Setters
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductImageUrl() {
        return productImageUrl;
    }

    public void setProductImageUrl(String productImageUrl) {
        this.productImageUrl = productImageUrl;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
        // Recalculate total when price changes
        calculateTotal();
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        // Recalculate total when quantity changes
        calculateTotal();
    }

    public double getItemTotal() {
        return itemTotal;
    }

    public void setItemTotal(double itemTotal) {
        this.itemTotal = itemTotal;
    }

    // Helper method to calculate total
    private void calculateTotal() {
        this.itemTotal = this.productPrice * this.quantity;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "productId='" + productId + '\'' +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                ", quantity=" + quantity +
                ", itemTotal=" + itemTotal +
                '}';
    }
}

