package com.kce.shopverse.cart.service;

import com.kce.shopverse.cart.entity.CartItem;
import com.kce.shopverse.cart.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    // Add item to cart
    public CartItem addToCart(CartItem item) {
        return cartRepository.save(item);
    }

    // Get cart by user email
    public List<CartItem> getUserCart(String email) {
        return cartRepository.findByUserEmail(email);
    }

    // Update quantity
    public CartItem updateQuantity(String id, Integer quantity) {
        CartItem item = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        item.setQuantity(quantity);
        return cartRepository.save(item);
    }

    // Remove single item
    public String removeItem(String id) {
        cartRepository.deleteById(id);
        return "Item removed from cart";
    }

    // Clear entire cart
    public String clearCart(String email) {
        cartRepository.deleteByUserEmail(email);
        return "Cart cleared";
    }
}
