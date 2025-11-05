package com.example.arkapurchase.infraestructure.adapter.out.order;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.example.arkapurchase.domain.ports.out.OrderPort;
import com.example.arkapurchase.infraestructure.dto.order.OrderRequestDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OrderFeignAdapter implements OrderPort {

  private final OrderFeignClient client;

  @Override
  public OrderResponseDto createFromCart(Long userId) {
    if (userId == null || userId <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId inválido");
    return client.createFromCart(userId);
  }

  @Override
  public OrderResponseDto create(OrderRequestDto request) {
    if (request == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "request nulo");
    return client.create(request);
  }

  @Override
  public OrderResponseDto getById(Long orderId) {
    if (orderId == null || orderId <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "orderId inválido");
    return client.getOrderById(orderId);
  }

  @Override
  public List<OrderResponseDto> getAllOrders() {
    return client.getAllOrders();
  }

  @Override
  public List<OrderResponseDto> getOrdersByStatus(String status) {
    String normalized = status == null ? "" : status.trim().toUpperCase();
    if (normalized.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "status vacío");

    Object any = client.getOrdersByStatusAny(normalized);

    if (any instanceof List<?> list) {
      return mapList(list);
    }
    if (any instanceof Map<?, ?> map) {
      Object payload = firstPresent(map, "data", "orders", "items", "content", "results");
      if (payload instanceof List<?> list) return mapList(list);
      throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Formato inesperado desde order-service");
    }
    throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Respuesta no interpretable desde order-service");
  }

  private List<OrderResponseDto> mapList(List<?> list) {
    List<OrderResponseDto> out = new ArrayList<>();
    for (Object o : list) {
      if (o instanceof Map<?, ?> m) out.add(mapOrder(m));
    }
    return out;
  }

  @SuppressWarnings("unchecked")
  private OrderResponseDto mapOrder(Map<?, ?> m) {
    OrderResponseDto dto = new OrderResponseDto();
    dto.setId(toLong(firstPresent(m, "id", "orderId", "order_id")));
    dto.setStatus(toStr(firstPresent(m, "status", "state")));
    dto.setTotalAmount(toBig(firstPresent(m, "totalAmount", "total", "amount", "total_amount")));
    dto.setUserId(toLong(firstPresent(m, "userId", "clientId", "customerId", "user_id", "customer_id", "client_id")));
    dto.setCreatedAt(toInstant(firstPresent(m, "createdAt", "created_at", "creationDate", "creation_date", "created")));

    Object itemsAny = firstPresent(m, "items", "orderItems", "lines", "details", "order_items");
    if (itemsAny instanceof List<?> itemsList) {
      List<OrderResponseDto.OrderItemDto> items = new ArrayList<>();
      for (Object io : itemsList) {
        if (io instanceof Map<?, ?> im) items.add(mapItem(im));
      }
      dto.setItems(items);
    }
    return dto;
  }

  private OrderResponseDto.OrderItemDto mapItem(Map<?, ?> im) {
    OrderResponseDto.OrderItemDto item = new OrderResponseDto.OrderItemDto();
    item.setProductId(toLong(firstPresent(im, "productId", "product_id", "sku", "itemId", "item_id")));
    item.setQty(toInt(firstPresent(im, "qty", "quantity", "amount", "units")));
    item.setPrice(toBig(firstPresent(im, "price", "unitPrice", "unit_price")));
    item.setLineTotal(toBig(firstPresent(im, "lineTotal", "total", "line_total", "subtotal")));
    return item;
  }

  // ---------- utilidades de parsing/alias ----------
  private static Object firstPresent(Map<?, ?> map, String... keys) {
    for (String k : keys) {
      if (map.containsKey(k) && map.get(k) != null) return map.get(k);
    }
    return null;
  }

  private static Long toLong(Object v) {
    if (v == null) return null;
    if (v instanceof Number n) return n.longValue();
    String s = v.toString().trim();
    if (s.isEmpty()) return null;
    return Long.valueOf(s);
  }

  private static Integer toInt(Object v) {
    if (v == null) return null;
    if (v instanceof Number n) return n.intValue();
    String s = v.toString().trim();
    if (s.isEmpty()) return null;
    return Integer.valueOf(s);
  }

  private static String toStr(Object v) {
    return v == null ? null : v.toString();
  }

  private static BigDecimal toBig(Object v) {
    if (v == null) return null;
    if (v instanceof BigDecimal b) return b;
    if (v instanceof Number n) return new BigDecimal(n.toString());
    String s = v.toString().trim();
    if (s.isEmpty()) return null;
    return new BigDecimal(s);
  }

  private static Instant toInstant(Object v) {
    if (v == null) return null;
    if (v instanceof Instant i) return i;
    if (v instanceof Number n) return Instant.ofEpochMilli(n.longValue());
    String s = v.toString().trim();
    if (s.isEmpty()) return null;
    try { return Instant.parse(s); } catch (Exception ignore) { }
    try { return Instant.ofEpochMilli(Long.parseLong(s)); } catch (Exception ignore) { }
    return null;
  }
}
