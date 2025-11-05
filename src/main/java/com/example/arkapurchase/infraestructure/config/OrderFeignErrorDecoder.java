package com.example.arkapurchase.infraestructure.config;

import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class OrderFeignErrorDecoder implements ErrorDecoder {
  @Override
  public Exception decode(String methodKey, Response response) {
    int status = response.status();
    String detail = "order-service " + status + " on " + methodKey;
    if (status >= 500) return new ResponseStatusException(HttpStatus.BAD_GATEWAY, detail);
    if (status == 404) return new ResponseStatusException(HttpStatus.NOT_FOUND, detail);
    if (status == 400) return new ResponseStatusException(HttpStatus.BAD_REQUEST, detail);
    if (status == 401) return new ResponseStatusException(HttpStatus.UNAUTHORIZED, detail);
    if (status == 403) return new ResponseStatusException(HttpStatus.FORBIDDEN, detail);
    return new ResponseStatusException(HttpStatus.BAD_GATEWAY, detail);
  }
}


