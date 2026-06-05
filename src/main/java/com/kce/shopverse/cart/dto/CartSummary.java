package com.kce.shopverse.cart.dto;

public class CartSummary {

    private Double subtotal;
    private Double gst;
    private Double delivery;
    private Double total;

    // 🔹 Default Constructor (IMPORTANT for Spring)
    public CartSummary() {
    }

    // 🔹 Parameterized Constructor (THIS FIXES YOUR ERROR)
    public CartSummary(Double subtotal, Double gst, Double delivery, Double total) {
        this.subtotal = subtotal;
        this.gst = gst;
        this.delivery = delivery;
        this.total = total;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getGst() {
        return gst;
    }

    public void setGst(Double gst) {
        this.gst = gst;
    }

    public Double getDelivery() {
        return delivery;
    }

    public void setDelivery(Double delivery) {
        this.delivery = delivery;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
}