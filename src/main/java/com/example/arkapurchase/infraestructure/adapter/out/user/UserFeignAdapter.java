package com.example.arkapurchase.infraestructure.adapter.out.user;

import com.example.arkapurchase.domain.ports.out.UserPort;
import com.example.arkapurchase.infraestructure.dto.user.UserResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;


@Component
@RequiredArgsConstructor
public class UserFeignAdapter implements UserPort {

    private final UserFeignClient client;

    @Override
    public Optional<UserResponseDto> findById(Long id) {
        if (id == null) throw new IllegalArgumentException("userId null");
        try {
            return Optional.ofNullable(client.getById(id)); 
        } catch (ResponseStatusException ex) {
            if (ex.getStatusCode().is4xxClientError() || ex.getStatusCode().is5xxServerError()) {
                throw ex;
            }
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "User API error", ex);
        }
    }
}
