package com.kce.shopverse.cart.service;

import com.kce.shopverse.cart.dto.ProductDTO;
import com.kce.shopverse.cart.dto.CartSummary;
import com.kce.shopverse.cart.entity.CartItem;
import com.kce.shopverse.cart.repository.CartRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final RestTemplate restTemplate;

    private final String PRODUCT_SERVICE_URL =
            "http://localhost:8082/api/products/view/";

    public CartService(CartRepository cartRepository,
                       RestTemplate restTemplate) {
        this.cartRepository = cartRepository;
        this.restTemplate = restTemplate;
    }

    /* ================= ADD TO CART ================= */
    public CartItem addToCart(CartItem item) {

        if (item.getProductId() == null || item.getProductId().isEmpty()) {
            throw new RuntimeException("Product ID is missing");
        }

        if (item.getQuantity() == null || item.getQuantity() <= 0) {
            item.setQuantity(1);
        }

        ProductDTO product = fetchProduct(item.getProductId());

        if (product.getStock() < item.getQuantity()) {
            throw new RuntimeException("Not enough stock available");
        }

        List<CartItem> existingItems =
                cartRepository.findByUserEmail(item.getUserEmail());

        for (CartItem existing : existingItems) {

            if (existing.getProductId().equals(item.getProductId())) {

                int newQty = existing.getQuantity() + item.getQuantity();

                if (newQty > product.getStock()) {
                    throw new RuntimeException("Stock limit exceeded");
                }

                existing.setQuantity(newQty);
                existing.setProductName(product.getTitle());
                existing.setPrice(product.getPrice());
                existing.setStock(product.getStock());
                existing.setSellerEmail(product.getSellerEmail());  // 🔥 FIX

                if (product.getImages() != null &&
                        !product.getImages().isEmpty()) {
                    existing.setImage(product.getImages().get(0));
                }

                return cartRepository.save(existing);
            }
        }

        item.setProductName(product.getTitle());
        item.setPrice(product.getPrice());
        item.setStock(product.getStock());
        item.setSellerEmail(product.getSellerEmail()); // 🔥 FIX

        if (product.getImages() != null &&
                !product.getImages().isEmpty()) {
            item.setImage(product.getImages().get(0));
        }

        return cartRepository.save(item);
    }

    /* ================= GET USER CART ================= */
    public List<CartItem> getUserCart(String email) {

        List<CartItem> cartItems =
                cartRepository.findByUserEmail(email);

        for (CartItem item : cartItems) {

            ProductDTO product = fetchProduct(item.getProductId());

            item.setProductName(product.getTitle());
            item.setPrice(product.getPrice());
            item.setStock(product.getStock());
            item.setSellerEmail(product.getSellerEmail()); // 🔥 FIX

            if (product.getImages() != null &&
                    !product.getImages().isEmpty()) {
                item.setImage(product.getImages().get(0));
            }
        }

        return cartItems;
    }

    /* ================= UPDATE QUANTITY ================= */
    public CartItem updateQuantity(String id, Integer quantity) {

        CartItem item = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        ProductDTO product = fetchProduct(item.getProductId());

        if (quantity > product.getStock()) {
            throw new RuntimeException("Stock limit exceeded");
        }

        item.setQuantity(quantity);
        return cartRepository.save(item);
    }

    /* ================= REMOVE ITEM ================= */
    public String removeItem(String id) {
        cartRepository.deleteById(id);
        return "Item removed";
    }

    /* ================= CLEAR CART ================= */
    public String clearCart(String email) {
        cartRepository.deleteByUserEmail(email);
        return "Cart cleared";
    }

    /* ================= CART SUMMARY ================= */
    public CartSummary getCartSummary(String email) {

        List<CartItem> items =
                cartRepository.findByUserEmail(email);

        double subtotal = 0;

        for (CartItem item : items) {

            ProductDTO product = fetchProduct(item.getProductId());

            if (product.getStock() > 0) {
                subtotal += product.getPrice() * item.getQuantity();
            }
        }

        subtotal = round(subtotal);

        double gst = round(subtotal * 0.18);
        double delivery = subtotal > 0 ? 99.0 : 0.0;
        double totalAmount = round(subtotal + gst + delivery);

        return new CartSummary(subtotal, gst, delivery, totalAmount);
    }

    private ProductDTO fetchProduct(String productId) {

        ProductDTO product =
                restTemplate.getForObject(
                        PRODUCT_SERVICE_URL + productId,
                        ProductDTO.class
                );

        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        return product;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}