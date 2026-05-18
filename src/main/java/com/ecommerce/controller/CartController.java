package com.ecommerce.controller;

import com.ecommerce.dto.AppDtos.*;
import com.ecommerce.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Cart", description = "Shopping cart endpoints")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    @Operation(summary = "Get my cart")
    public ResponseEntity<ApiResponse<CartResponse>> getCart(Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Cart fetched",
                cartService.getCart(auth.getName())));
    }

    @PostMapping("/add")
    @Operation(summary = "Add item to cart")
    public ResponseEntity<ApiResponse<CartResponse>> addToCart(
            @Valid @RequestBody AddToCartRequest request, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Item added to cart",
                cartService.addToCart(auth.getName(), request)));
    }

    @PutMapping("/item/{cartItemId}")
    @Operation(summary = "Update cart item quantity")
    public ResponseEntity<ApiResponse<CartResponse>> updateCartItem(
            @PathVariable Long cartItemId,
            @RequestParam Integer quantity,
            Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Cart updated",
                cartService.updateCartItem(auth.getName(), cartItemId, quantity)));
    }

    @DeleteMapping("/item/{cartItemId}")
    @Operation(summary = "Remove item from cart")
    public ResponseEntity<ApiResponse<CartResponse>> removeFromCart(
            @PathVariable Long cartItemId, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.success("Item removed",
                cartService.removeFromCart(auth.getName(), cartItemId)));
    }

    @DeleteMapping("/clear")
    @Operation(summary = "Clear entire cart")
    public ResponseEntity<ApiResponse<Void>> clearCart(Authentication auth) {
        cartService.clearCart(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Cart cleared", null));
    }
}
