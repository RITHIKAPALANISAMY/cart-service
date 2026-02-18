package com.kce.shopverse.cart.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "cart_items")
public class CartItem {

    @Id
    private String id;   // MongoDB ObjectId

    private String userEmail;
    private Long productId;
    private String productName;
    private Double price;
    private Integer quantity;

    public CartItem() {}

    public CartItem(String userEmail, Long productId,
                    String productName, Double price, Integer quantity) {
        this.userEmail = userEmail;
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public Double getTotalPrice() {
        return price * quantity;
    }

    // Getters & Setters
    public String getId() { return id; }
    public String getUserEmail() { return userEmail; }
    public Long getProductId() { return productId; }
    public String getProductName() { return productName; }
    public Double getPrice() { return price; }
    public Integer getQuantity() { return quantity; }

    public void setId(String id) { this.id = id; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public void setProductId(Long productId) { this.productId = productId; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setPrice(Double price) { this.price = price; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
