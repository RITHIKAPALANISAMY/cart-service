package com.kce.shopverse.cart.repository;

import com.kce.shopverse.cart.entity.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CartRepository extends MongoRepository<CartItem, String> {

    List<CartItem> findByUserEmail(String userEmail);

    void deleteByUserEmail(String userEmail);

    void deleteByUserEmailAndProductId(String userEmail, String productId);}
