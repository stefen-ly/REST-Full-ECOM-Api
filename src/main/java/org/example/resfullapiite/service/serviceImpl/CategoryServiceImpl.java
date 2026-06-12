package org.example.resfullapiite.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.categorydto.CategoryRequest;
import org.example.resfullapiite.dto.categorydto.CategoryResponse;
import org.example.resfullapiite.dto.categorydto.CategoryUpdateRequest;
import org.example.resfullapiite.entity.Category;
import org.example.resfullapiite.exception.NotfoundException;
import org.example.resfullapiite.exception.ResourceAlreadyExistException;
import org.example.resfullapiite.mapper.CategoryMapper;
import org.example.resfullapiite.repository.CategoryRepository;
import org.example.resfullapiite.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    public CategoryResponse create(CategoryRequest request) {

        if (repository.existsByName(request.name())) {
            throw new ResourceAlreadyExistException(
                    "Category name already exists: " + request.name()
            );
        }

        Category category = mapper.toEntity(request);

        return mapper.toResponse(repository.save(category));
    }

    @Override
    public CategoryResponse update(Long id, CategoryUpdateRequest request) {

        Category category = repository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new NotfoundException("Category not found with id: " + id));

        if (request.name() != null
                && repository.existsByNameAndIdNot(request.name(), id)) {

            throw new ResourceAlreadyExistException(
                    "Category name already exists: " + request.name()
            );
        }

        if (request.name() != null) {
            category.setName(request.name());
        }

        if (request.description() != null) {
            category.setDescription(request.description());
        }

        return mapper.toResponse(repository.save(category));
    }

    @Override
    public void delete(Long id) {

        Category category = repository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new NotfoundException("Category not found with id: " + id));

        category.setDeleted(true);

        repository.save(category);
    }

    @Override
    public List<CategoryResponse> findAll() {

        return repository.findByIsDeletedFalse()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public CategoryResponse findById(Long id) {

        return repository.findByIdAndIsDeletedFalse(id)
                .map(mapper::toResponse)
                .orElseThrow(() ->
                        new NotfoundException("Category not found with id: " + id));
    }

    @Override
    public Page<CategoryResponse> search(String keyword, Pageable pageable) {

        return repository
                .findByIsDeletedFalseAndNameContainingIgnoreCaseOrIsDeletedFalseAndDescriptionContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                )
                .map(mapper::toResponse);
    }
}