package org.example.resfullapiite.mapper;

import org.example.resfullapiite.dto.productdto.ProductRequest;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.entity.Product;
import org.example.resfullapiite.entity.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface ProductMapper {

    @Mapping(source = "category", target = "category")
    ProductResponse toResponse(Product product);
    Product toEntity(ProductRequest request);

    default Set<String> mapToString(Set<Tag> tags ){
        return tags.stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());
    }
}