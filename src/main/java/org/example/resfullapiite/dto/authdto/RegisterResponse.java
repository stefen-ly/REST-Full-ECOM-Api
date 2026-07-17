package org.example.resfullapiite.dto.authdto;

public record RegisterResponse(
        Long id ,
        String username,
        String email ,
        String firstName,
        String lastName,
        String gender,
        String biography
) {
}
