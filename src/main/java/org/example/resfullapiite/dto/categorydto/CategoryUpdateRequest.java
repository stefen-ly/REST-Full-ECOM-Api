package org.example.resfullapiite.dto.categorydto;

public record CategoryUpdateRequest(
        String name,
        String description
) {}