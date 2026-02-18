package com.kce.shopverse.cart.controller;

import com.kce.shopverse.cart.entity.CartItem;
import com.kce.shopverse.cart.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add item
    @PostMapping
    public CartItem addToCart(@RequestBody CartItem item) {
        return cartService.addToCart(item);
    }

    // Get user cart
    @GetMapping("/{email}")
    public List<CartItem> getUserCart(@PathVariable String email) {
        return cartService.getUserCart(email);
    }

    // Update quantity
    @PutMapping("/{id}/{quantity}")
    public CartItem updateQuantity(@PathVariable String id,
                                   @PathVariable Integer quantity) {
        return cartService.updateQuantity(id, quantity);
    }

    // Remove single item
    @DeleteMapping("/{id}")
    public String removeItem(@PathVariable String id) {
        return cartService.removeItem(id);
    }

    // Clear full cart
    @DeleteMapping("/clear/{email}")
    public String clearCart(@PathVariable String email) {
        return cartService.clearCart(email);
    }
}
