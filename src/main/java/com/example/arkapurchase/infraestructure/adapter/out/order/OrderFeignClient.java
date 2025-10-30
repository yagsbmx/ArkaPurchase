package com.example.arkapurchase.infraestructure.adapter.out.order;

import com.example.arkapurchase.infraestructure.dto.order.OrderRequestDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(
  name = "order-service",
  configuration = com.example.arkapurchase.infraestructure.config.FeignAuthForwardConfig.class
)
public interface OrderFeignClient {

  @PostMapping("/api/orders")
  ResponseEntity<OrderResponseDto> create(@RequestBody OrderRequestDto request);

  @GetMapping("/api/orders/{id}")
  ResponseEntity<OrderResponseDto> get(@PathVariable("id") Long id);
}
