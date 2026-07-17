package org.example.resfullapiite.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.productdto.ProductRequest;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.dto.productdto.UpdateProductRequest;
import org.example.resfullapiite.entity.Category;
import org.example.resfullapiite.entity.Product;
import org.example.resfullapiite.entity.Tag;
import org.example.resfullapiite.exception.NotfoundException;
import org.example.resfullapiite.exception.ResourceAlreadyExistException;
import org.example.resfullapiite.mapper.ProductMapper;
import org.example.resfullapiite.repository.CategoryRepository;
import org.example.resfullapiite.repository.ProductRepository;
import org.example.resfullapiite.repository.TagRepository;
import org.example.resfullapiite.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;
    private final TagRepository tagRepository;

    @Override
    public ProductResponse create(ProductRequest request) {

        Category category = categoryRepository.findByIdAndIsDeletedFalse(
                        request.categoryId()
                ).orElseThrow(() ->
                        new NotfoundException(
                                "Category not found with id: "
                                        + request.categoryId()
                        ));

        if (repository.existsByNameAndIsDeletedFalse(request.name())) {
            throw new ResourceAlreadyExistException(
                    "Product name already exists: "
                            + request.name()
            );
        }

        Product product = mapper.toEntity(request);

        product.setCategory(category);

        if (request.tagIds() != null &&
                !request.tagIds().isEmpty()) {

            Set<Tag> tags =
                    request.tagIds()
                            .stream()
                            .map(id ->
                                    tagRepository.findById(id)
                                            .orElseThrow(() ->
                                                    new NotfoundException(
                                                            "Tag not found with id: "
                                                                    + id
                                                    )))
                            .collect(Collectors.toSet());

            product.setTags(tags);
        }

        product.setIsAvailable(true);

        product = repository.save(product);

        return mapper.toResponse(product);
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

        Product product =
                repository.findByIdAndIsDeletedFalse(id)
                        .orElseThrow(() ->
                                new NotfoundException(
                                        "Product not found with id: "
                                                + id
                                ));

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
                && repository.existsByNameAndIdNot(
                request.name(),
                id
        )) {

            throw new ResourceAlreadyExistException(
                    "Product name already exists: " + request.name()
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

        //product.setDeleted(true);

        repository.save(product);
    }

    @Override
    public Page<ProductResponse> search(
            String keyword,
            Pageable pageable
    ) {

        return repository
                .findByIsDeletedFalseAndNameContainingIgnoreCaseOrIsDeletedFalseAndDescriptionContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                )
                .map(mapper::toResponse);
    }
}