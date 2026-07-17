package org.example.resfullapiite.dto.tagdto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TagRequest(

        @NotBlank(message = "name is required")
        @Size(max = 100)
        String name,

        @Size(max = 255)
        String description
) {
}