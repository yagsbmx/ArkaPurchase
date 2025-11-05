package com.example.arkapurchase.domain.ports.out;

import com.example.arkapurchase.infraestructure.dto.cart.CartResponseDto;

public interface ShoppingCartPort {

    CartResponseDto getCartByUserId(Long userId);

    void clearCart(Long userId);
}

