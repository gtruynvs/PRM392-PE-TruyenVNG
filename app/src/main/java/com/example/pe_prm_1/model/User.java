package com.example.pe_prm_1.model;

import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

/**
 * User model class for Firestore database
 * This class represents a user in the application
 */
public class User {
    
    private String fullName;
    private String email;
    private String password;
    
    @ServerTimestamp
    private Date createdAt;

    // Empty constructor required for Firestore
    public User() {
    }

    // Constructor with parameters
    public User(String fullName, String email, String password) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}

