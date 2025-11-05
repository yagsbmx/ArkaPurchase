package com.example.arkapurchase.domain.ports.out;

import java.util.List;
import com.example.arkapurchase.infraestructure.dto.order.OrderRequestDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;

public interface OrderPort {
  OrderResponseDto createFromCart(Long userId);
  OrderResponseDto create(OrderRequestDto request);
  OrderResponseDto getById(Long orderId);
  List<OrderResponseDto> getAllOrders();
  List<OrderResponseDto> getOrdersByStatus(String status);
}



