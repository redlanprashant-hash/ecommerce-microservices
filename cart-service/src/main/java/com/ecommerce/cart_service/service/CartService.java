package com.ecommerce.cart_service.service;

import com.ecommerce.cart_service.model.CartItems;

import java.util.List;

public interface CartService {

    CartItems addToCart(CartItems cartItems);

    List<CartItems> getUserCart(Long userId);

    void removeItems(Long userId, Long productId);
}
