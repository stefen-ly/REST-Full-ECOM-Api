package org.example.resfullapiite.dto.productdto;

import org.example.resfullapiite.dto.categorydto.CategoryResponse;
import org.example.resfullapiite.dto.tagdto.TagResponse;

import java.math.BigDecimal;
import java.util.Set;

public record ProductResponse(
        Long id ,
        String name,
        String description,
        BigDecimal price,
        String slug,
        String thumbnail,
        Integer qty ,
        CategoryResponse category,
        // Set<TagResponse> tags
        Set<String> tags
) {}