package com.example.arkapurchase.infraestructure.adapter.out.user;

import com.example.arkapurchase.infraestructure.dto.user.UserResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
    name = "user-service",
    configuration = com.example.arkapurchase.infraestructure.config.FeignAuthForwardConfig.class
)
public interface UserFeignClient {
    @GetMapping("/api/users/{id}")
    ResponseEntity<UserResponseDto> getById(@PathVariable("id") Long id);
}
