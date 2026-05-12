package com.ecommerce.cart_service.service.impl;

import com.ecommerce.cart_service.model.CartItems;
import com.ecommerce.cart_service.repository.CartRepository;
import com.ecommerce.cart_service.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Override
    public CartItems addToCart(CartItems cartItem) {



        return cartRepository.findByUserIdAndProductId(cartItem.getUserId(),cartItem.getProductId())
                .map(existingItem -> {
                    // ✅ If exists → increase quantity
                    existingItem.setQuantity(existingItem.getQuantity() + cartItem.getQuantity());
                    return cartRepository.save(existingItem);
                }).orElseGet(() -> {
                    // ✅ If not exists → save new
                    return cartRepository.save(cartItem);
                });
    }

    @Override
    public List<CartItems> getUserCart(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    @Override
    public void removeItems(Long userId, Long productId) {
        cartRepository.deleteByUserIdAndProductId(userId,productId);
    }
}
