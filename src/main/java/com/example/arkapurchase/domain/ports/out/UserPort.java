package com.example.arkapurchase.domain.ports.out;


import java.util.Optional;

import com.example.arkapurchase.infraestructure.dto.user.UserResponseDto;

public interface UserPort {
    Optional<UserResponseDto> findById(Long id);
}