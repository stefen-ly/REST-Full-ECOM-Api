package org.example.resfullapiite.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.productdto.ProductRequest;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.dto.productdto.UpdateProductRequest;
import org.example.resfullapiite.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ProductResponse create(
            @Valid @RequestBody ProductRequest request
    ) {

        return productService.create(request);

    }

    @GetMapping
    public Page<ProductResponse> findAll(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction
    ) {

        Sort sort =
                direction.equalsIgnoreCase("desc")
                        ? Sort.by(sortBy).descending()
                        : Sort.by(sortBy).ascending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        return productService.findAll(pageable);
    }

    @GetMapping("/page")
    public Page<ProductResponse> findAllPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        return productService.findAll(pageable);
    }

    @GetMapping("/search")
    public Page<ProductResponse> search(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        return productService.search(keyword, pageable);
    }

    @GetMapping("/{id}")
    public ProductResponse findById(
            @PathVariable Long id
    ) {

        return productService.findById(id);
    }

    @PatchMapping("/{id}")
    public ProductResponse update(
            @PathVariable Long id,
            @RequestBody UpdateProductRequest request
    ) {

        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}