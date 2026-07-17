package org.example.resfullapiite.dto.userDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        String email,
        String password,
        String profileUrl ,
        String bio
) {}