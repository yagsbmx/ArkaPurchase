package com.example.arkapurchase.infraestructure.adapter.out.order;

import com.example.arkapurchase.domain.ports.out.OrderPort;
import com.example.arkapurchase.infraestructure.dto.order.OrderRequestDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderFeignAdapter implements OrderPort {

  private final OrderFeignClient client;

  @Override
  public OrderResponseDto createOrder(OrderRequestDto request) {
    ResponseEntity<OrderResponseDto> resp = client.create(request);
    if (!resp.getStatusCode().is2xxSuccessful() || resp.getBody()==null) {
      throw new IllegalStateException("Fallo creando la orden en order-service");
    }
    return resp.getBody();
  }

  @Override
  public OrderResponseDto getOrder(Long id) {
    ResponseEntity<OrderResponseDto> resp = client.get(id);
    if (!resp.getStatusCode().is2xxSuccessful() || resp.getBody()==null) {
      throw new IllegalStateException("No se pudo obtener la orden " + id);
    }
    return resp.getBody();
  }
}