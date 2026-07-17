package org.example.resfullapiite.dto.categorydto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(

        @NotBlank(message = "name is required")
        @Size(min = 1, max = 100)
        String name,

        @Size(max = 255)
        String description,
        String icon,
        Long parentCategoryId
) {}