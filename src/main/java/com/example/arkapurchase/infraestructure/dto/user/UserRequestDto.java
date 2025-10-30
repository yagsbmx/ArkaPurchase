package com.example.arkapurchase.infraestructure.dto.user;

import lombok.Data;

@Data
public class UserRequestDto {
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address;
    private String country;
    private String city;
    private String role;
    private boolean active;
}