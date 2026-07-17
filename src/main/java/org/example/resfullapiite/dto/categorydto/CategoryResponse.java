package org.example.resfullapiite.dto.categorydto;

import lombok.Builder;

import java.util.List;

@Builder
public record CategoryResponse(
        Long id,
        String name,
        String description,
        List<CategoryResponse> subCategories
) {}