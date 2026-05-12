package com.ecommerce.cart_service.controller;

import com.ecommerce.cart_service.model.CartItems;
import com.ecommerce.cart_service.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    //Add item to cart
    @PostMapping
    public CartItems addToCart(@RequestHeader("X-User-Id") Long userId,@Valid @RequestBody CartItems cartItem){
        cartItem.setUserId(userId);
        return cartService.addToCart(cartItem);
    }

    //Get user cart
    @GetMapping
    public List<CartItems> getUserCart(@RequestHeader("X-User-Id") Long userId){
        return cartService.getUserCart(userId);
    }

    //Remove Items
    @DeleteMapping
    public void removeItems(@RequestHeader("X-User-id") Long userId,
                            @RequestParam Long productId){
        cartService.removeItems(userId,productId);
    }


}
