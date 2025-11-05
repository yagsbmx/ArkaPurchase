package com.example.arkapurchase.infraestructure.adapter.out.shoppingcart;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.example.arkapurchase.infraestructure.dto.cart.CartResponseDto;

@FeignClient(name = "shoppingcart-service", path = "/api/carts")
public interface ShoppingCartFeignClient {

    @GetMapping("/{userId}")
    CartResponseDto getCartByUserId(@PathVariable("userId") Long userId);

    @DeleteMapping("/{userId}/clear")
    void clearCart(@PathVariable("userId") Long userId);
}