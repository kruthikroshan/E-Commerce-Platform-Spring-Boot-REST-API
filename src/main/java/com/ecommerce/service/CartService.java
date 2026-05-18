package com.ecommerce.service;

import com.ecommerce.dto.AppDtos.*;

public interface CartService {
    CartResponse getCart(String userEmail);
    CartResponse addToCart(String userEmail, AddToCartRequest request);
    CartResponse updateCartItem(String userEmail, Long cartItemId, Integer quantity);
    CartResponse removeFromCart(String userEmail, Long cartItemId);
    void clearCart(String userEmail);
}
