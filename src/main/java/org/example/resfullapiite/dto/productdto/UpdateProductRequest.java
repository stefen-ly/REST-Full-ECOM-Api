package org.example.resfullapiite.dto.productdto;

import java.math.BigDecimal;

public record UpdateProductRequest(
        String name,
        String description,
        BigDecimal price,
        Long categoryId
) {}