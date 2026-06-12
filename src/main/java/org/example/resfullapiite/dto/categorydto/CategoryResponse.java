package org.example.resfullapiite.dto.categorydto;

public record CategoryResponse(
        Long id,
        String name,
        String description
) {}