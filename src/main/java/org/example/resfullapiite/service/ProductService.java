package org.example.resfullapiite.service;

import org.example.resfullapiite.dto.productdto.ProductRequest;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.dto.productdto.UpdateProductRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);

    List<ProductResponse> findAll();

    Page<ProductResponse> findAll(Pageable pageable);

    ProductResponse findById(Long id);

    ProductResponse update(Long id, UpdateProductRequest request);

    void delete(Long id);

    Page<ProductResponse> search(String keyword, Pageable pageable);
}