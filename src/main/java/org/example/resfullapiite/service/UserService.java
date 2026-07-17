package org.example.resfullapiite.service;

import org.example.resfullapiite.dto.userDto.UserRequest;
import org.example.resfullapiite.dto.userDto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request );
    List<UserResponse> getAllUsers();
    UserResponse getUserByKeycloakId(String keycloakId);
}
