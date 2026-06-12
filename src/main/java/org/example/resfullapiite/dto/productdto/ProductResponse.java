package org.example.resfullapiite.dto.productdto;


import org.example.resfullapiite.dto.categorydto.CategoryResponse;

public record ProductResponse(
        Long id,
        String name,
        String description,
        Float price,
        CategoryResponse category
) {}