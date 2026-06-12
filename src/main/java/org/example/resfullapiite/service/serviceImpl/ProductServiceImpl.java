package org.example.resfullapiite.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.productdto.ProductRequest;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.dto.productdto.UpdateProductRequest;
import org.example.resfullapiite.entity.Category;
import org.example.resfullapiite.entity.Product;
import org.example.resfullapiite.exception.NotfoundException;
import org.example.resfullapiite.exception.ResourceAlreadyExistException;
import org.example.resfullapiite.mapper.ProductMapper;
import org.example.resfullapiite.repository.CategoryRepository;
import org.example.resfullapiite.repository.ProductRepository;
import org.example.resfullapiite.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;

    @Override
    public ProductResponse create(ProductRequest request) {

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() ->
                        new NotfoundException("Category not found"));

        if (repository.existsByName(request.name())) {
            throw new ResourceAlreadyExistException(
                    "Product name already exists: " + request.name()
            );
        }

        Product product = mapper.toEntity(request);
        product.setCategory(category);

        return mapper.toResponse(repository.save(product));
    }

    @Override
    public List<ProductResponse> findAll() {

        return repository.findByIsDeletedFalse()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public Page<ProductResponse> findAll(Pageable pageable) {

        return repository.findByIsDeletedFalse(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public ProductResponse findById(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new NotfoundException("Product not found"));

        if (Boolean.TRUE.equals(product.isDeleted())) {
            throw new NotfoundException("Product not found");
        }

        return mapper.toResponse(product);
    }

    @Override
    public ProductResponse update(
            Long id,
            UpdateProductRequest request
    ) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new NotfoundException("Product not found"));

        if (request.name() != null
                && repository.existsByName(request.name())
                && !request.name().equalsIgnoreCase(product.getName())) {

            throw new ResourceAlreadyExistException(
                    "Product name already exists: "
                            + request.name()
            );
        }

        if (request.name() != null) {
            product.setName(request.name());
        }

        if (request.description() != null) {
            product.setDescription(request.description());
        }

        if (request.price() != null) {
            product.setPrice(request.price());
        }

        if (request.categoryId() != null) {

            Category category =
                    categoryRepository.findById(request.categoryId())
                            .orElseThrow(() ->
                                    new NotfoundException(
                                            "Category not found"
                                    ));

            product.setCategory(category);
        }

        return mapper.toResponse(
                repository.save(product)
        );
    }

    @Override
    public void delete(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new NotfoundException(
                                "Product not found with id: "
                                        + id
                        ));

        product.setDeleted(true);

        repository.save(product);
    }

    @Override
    public Page<ProductResponse> search(
            String keyword,
            Pageable pageable
    ) {

        return repository
                .findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                )
                .map(mapper::toResponse);
    }
}