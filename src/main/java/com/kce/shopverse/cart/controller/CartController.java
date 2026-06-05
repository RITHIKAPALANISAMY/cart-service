package com.kce.shopverse.cart.controller;

import com.kce.shopverse.cart.dto.CartSummary;
import com.kce.shopverse.cart.entity.CartItem;
import com.kce.shopverse.cart.service.CartService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    /* ================= ADD TO CART ================= */
    @PostMapping
    public CartItem addToCart(@RequestBody CartItem item,
                              Authentication authentication) {

        String email = authentication.getName();

        if (item.getQuantity() == null || item.getQuantity() <= 0) {
            item.setQuantity(1);
        }

        item.setUserEmail(email);

        return cartService.addToCart(item);
    }

    /* ================= GET USER CART ================= */
    @GetMapping
    public List<CartItem> getUserCart(Authentication authentication) {

        String email = authentication.getName();
        return cartService.getUserCart(email);
    }

    /* ================= UPDATE QTY ================= */
    @PutMapping("/{id}/{quantity}")
    public CartItem updateQuantity(@PathVariable String id,
                                   @PathVariable Integer quantity) {

        return cartService.updateQuantity(id, quantity);
    }

    /* ================= REMOVE ================= */
    @DeleteMapping("/{id}")
    public String removeItem(@PathVariable String id) {
        return cartService.removeItem(id);
    }

    /* ================= CLEAR ================= */
    @DeleteMapping("/clear")
    public String clearCart(Authentication authentication) {

        String email = authentication.getName();
        return cartService.clearCart(email);
    }

    /* ================= SUMMARY ================= */
    @GetMapping("/summary")
    public CartSummary getSummary(Authentication authentication) {

        String email = authentication.getName();
        return cartService.getCartSummary(email);
    }
}