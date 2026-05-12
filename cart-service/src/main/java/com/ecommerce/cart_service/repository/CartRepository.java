package com.ecommerce.cart_service.repository;

import com.ecommerce.cart_service.model.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItems, Long> {

    List<CartItems> findByUserId(Long userId);

    void deleteByUserIdAndProductId(Long userId,Long productId);

    Optional<CartItems> findByUserIdAndProductId(Long userId, Long productId);

}
