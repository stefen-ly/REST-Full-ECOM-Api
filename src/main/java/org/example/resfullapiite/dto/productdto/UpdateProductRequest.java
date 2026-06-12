package org.example.resfullapiite.dto.productdto;

public record UpdateProductRequest(
        String name,
        String description,
        Float price,
        Long categoryId
) {}