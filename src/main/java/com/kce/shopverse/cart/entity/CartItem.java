package com.kce.shopverse.cart.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "cart_items")
public class CartItem {

    @Id
    private String id;

    private String userEmail;
    private String productId;
    private String productName;
    private Double price;
    private Integer quantity;

    // ✅ MUST be stored in Mongo (VERY IMPORTANT)
    private String sellerEmail;

    // 🔥 Runtime only fields (not stored in Mongo)
    @Transient
    private String image;

    @Transient
    private Integer stock;

    public CartItem() {
    }

    public CartItem(String userEmail, String productId,
                    String productName, Double price,
                    Integer quantity, String sellerEmail) {
        this.userEmail = userEmail;
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.sellerEmail = sellerEmail;
    }

    /* ================= BUSINESS LOGIC ================= */

    public Double getTotalPrice() {
        if (price == null || quantity == null) return 0.0;
        return price * quantity;
    }

    /* ================= GETTERS ================= */

    public String getId() { return id; }
    public String getUserEmail() { return userEmail; }
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public Double getPrice() { return price; }
    public Integer getQuantity() { return quantity; }
    public String getSellerEmail() { return sellerEmail; }
    public String getImage() { return image; }
    public Integer getStock() { return stock; }

    /* ================= SETTERS ================= */

    public void setId(String id) { this.id = id; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public void setProductId(String productId) { this.productId = productId; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setPrice(Double price) { this.price = price; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setSellerEmail(String sellerEmail) { this.sellerEmail = sellerEmail; }
    public void setImage(String image) { this.image = image; }
    public void setStock(Integer stock) { this.stock = stock; }
}