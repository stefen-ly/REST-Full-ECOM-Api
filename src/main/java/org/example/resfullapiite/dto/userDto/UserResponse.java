package org.example.resfullapiite.dto.userDto;

public record UserResponse(
        Long id ,
        String email,
        String profileUrl,
        String bio
) {}