package com.kce.shopverse.cart.dto;

import java.util.List;

public class ProductDTO {

    private String id;
    private String title;
    private Double price;
    private Integer stock;
    private List<String> images;
    private String sellerEmail;

    public String getSellerEmail() {
        return sellerEmail;
    }

    public void setSellerEmail(String sellerEmail) {
        this.sellerEmail = sellerEmail;
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public Double getPrice() { return price; }
    public Integer getStock() { return stock; }
    public List<String> getImages() { return images; }

    public void setId(String id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setPrice(Double price) { this.price = price; }
    public void setStock(Integer stock) { this.stock = stock; }
    public void setImages(List<String> images) { this.images = images; }
}