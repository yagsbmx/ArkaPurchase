package com.example.arkapurchase.infraestructure.adapter.out.user;

import com.example.arkapurchase.domain.ports.out.UserPort;
import com.example.arkapurchase.infraestructure.dto.user.UserResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserFeignAdapter implements UserPort {
    private final UserFeignClient client;

    @Override
    public Optional<UserResponseDto> findById(Long id) {
        ResponseEntity<UserResponseDto> resp = client.getById(id);
        if (resp.getStatusCode().is2xxSuccessful() && resp.getBody() != null) {
            return Optional.of(resp.getBody());
        }
        return Optional.empty();
    }
}
