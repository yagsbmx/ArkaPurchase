package com.example.arkapurchase.domain.ports.out;

import com.example.arkapurchase.infraestructure.dto.order.OrderRequestDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;

public interface OrderPort {
  OrderResponseDto createOrder(OrderRequestDto request);
  OrderResponseDto getOrder(Long id);
}
