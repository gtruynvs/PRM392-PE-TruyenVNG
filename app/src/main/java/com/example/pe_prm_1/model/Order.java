package com.example.pe_prm_1.model;

import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;
import java.util.List;

/**
 * Order model class for Firestore database
 * This class represents a complete order placed by a user
 */
public class Order {
    
    private String orderId;
    private String userId;           // User who placed the order
    private List<OrderItem> items;   // List of items in the order
    private double total;            // Total amount of the order
    private String status;           // Order status (e.g., "pending", "completed", "cancelled")
    
    @ServerTimestamp
    private Date createdAt;

    // Empty constructor required for Firestore
    public Order() {
    }

    // Constructor with parameters
    public Order(String userId, List<OrderItem> items, double total) {
        this.userId = userId;
        this.items = items;
        this.total = total;
        this.status = "pending";  // Default status
    }

    // Getters and Setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
        // Recalculate total when items change
        calculateTotal();
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    // Helper method to calculate total from items
    private void calculateTotal() {
        if (items != null) {
            double sum = 0.0;
            for (OrderItem item : items) {
                sum += item.getItemTotal();
            }
            this.total = sum;
        } else {
            this.total = 0.0;
        }
    }

    // Helper method to get total number of items
    public int getTotalItems() {
        if (items == null) {
            return 0;
        }
        int totalItems = 0;
        for (OrderItem item : items) {
            totalItems += item.getQuantity();
        }
        return totalItems;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", userId='" + userId + '\'' +
                ", total=" + total +
                ", status='" + status + '\'' +
                ", itemsCount=" + (items != null ? items.size() : 0) +
                ", createdAt=" + createdAt +
                '}';
    }
}

