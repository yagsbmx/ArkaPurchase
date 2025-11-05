package com.example.arkapurchase.infraestructure.adapter.out.shoppingcart;

import com.example.arkapurchase.domain.ports.out.ShoppingCartPort;
import com.example.arkapurchase.infraestructure.dto.cart.CartResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ShoppingCartFeignAdapter implements ShoppingCartPort {

    private final ShoppingCartFeignClient shoppingCartFeignClient;

    @Override
    public CartResponseDto getCartByUserId(Long userId) {
        log.info("Obteniendo carrito del usuario {}", userId);
        try {
            return shoppingCartFeignClient.getCartByUserId(userId);
        } catch (Exception e) {
            log.error("Error al obtener carrito del usuario {}: {}", userId, e.getMessage());
            throw new RuntimeException("Error al obtener carrito", e);
        }
    }

    @Override
    public void clearCart(Long userId) {
        log.info("Vaciando carrito del usuario {}", userId);
        try {
            shoppingCartFeignClient.clearCart(userId);
        } catch (Exception e) {
            log.error("Error al vaciar carrito del usuario {}: {}", userId, e.getMessage());
            throw new RuntimeException("Error al vaciar carrito", e);
        }
    }
}
