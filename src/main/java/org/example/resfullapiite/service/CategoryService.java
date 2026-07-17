package org.example.resfullapiite.service;

import org.example.resfullapiite.dto.categorydto.CategoryRequest;
import org.example.resfullapiite.dto.categorydto.CategoryResponse;
import org.example.resfullapiite.dto.categorydto.CategoryUpdateRequest;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    CategoryResponse create(CategoryRequest request);
    CategoryResponse update(Long id, CategoryUpdateRequest request);
    void delete(Long id);
    Page<CategoryResponse> findAll(Pageable pageable);
    CategoryResponse findById(Long id);
    Page<CategoryResponse> search(String keyword, Pageable pageable);
    List<CategoryResponse> findByParentCategoryId(String sortDirection);
}