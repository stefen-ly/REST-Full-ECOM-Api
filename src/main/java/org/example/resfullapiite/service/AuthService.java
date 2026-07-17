package org.example.resfullapiite.service;


import org.example.resfullapiite.dto.authdto.RegisterRequest;
import org.example.resfullapiite.dto.authdto.RegisterResponse;
import org.example.resfullapiite.dto.userDto.UserResponse;
import org.example.resfullapiite.dto.userDto.UserUpdateRequest;

public interface AuthService {
    RegisterResponse register(RegisterRequest request );

    UserResponse updateUser(String keycloakId, UserUpdateRequest request);

    void forgotPassword(String email);
}
