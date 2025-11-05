package com.example.arkapurchase.infraestructure.adapter.out.order;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.example.arkapurchase.infraestructure.config.FeignCommonConfig;
import com.example.arkapurchase.infraestructure.dto.order.OrderRequestDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;

@FeignClient(name = "order-service", path = "/api/orders", configuration = FeignCommonConfig.class)
public interface OrderFeignClient {

  @GetMapping
  List<OrderResponseDto> getAllOrders();

  @GetMapping("/filter/status/{status}")
  Object getOrdersByStatusAny(@PathVariable("status") String status);

  @GetMapping("/{orderId}")
  OrderResponseDto getOrderById(@PathVariable("orderId") Long orderId);

  @PostMapping("/from-cart/{userId}")
  OrderResponseDto createFromCart(@PathVariable("userId") Long userId);

  @PostMapping
  OrderResponseDto create(@RequestBody OrderRequestDto request);
}




