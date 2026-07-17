package org.example.resfullapiite.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.categorydto.CategoryRequest;
import org.example.resfullapiite.dto.categorydto.CategoryResponse;
import org.example.resfullapiite.dto.categorydto.CategoryUpdateRequest;
import org.example.resfullapiite.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public CategoryResponse create(@Valid @RequestBody CategoryRequest request) {
        return categoryService.create(request);
    }

    @PatchMapping("/{id}")
    public CategoryResponse update(
            @PathVariable Long id,
            @RequestBody CategoryUpdateRequest request
    ) {
        return categoryService.update(id, request);
    }

    @GetMapping
    public Page<CategoryResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        return categoryService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public CategoryResponse findById(@PathVariable Long id) {
        return categoryService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryService.delete(id);
    }

    @GetMapping("/search")
    public Page<CategoryResponse> search(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        return  categoryService.search(keyword, pageable);
    }

    @GetMapping("/parents")
    List<CategoryResponse> findByParentCategoryIsNull(@RequestParam("sort")  String name) {
        return categoryService.findByParentCategoryId(name);
    }
}