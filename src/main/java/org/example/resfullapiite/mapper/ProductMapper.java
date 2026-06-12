package org.example.resfullapiite.mapper;

import org.example.resfullapiite.dto.productdto.ProductRequest;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface ProductMapper {

    @Mapping(source = "category", target = "category")
    ProductResponse toResponse(Product product);

    Product toEntity(ProductRequest request);
}