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
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    public CategoryResponse create(CategoryRequest request) {

        Category category = mapper.toEntity(request);

        if(request.parentCategoryId() != null){
            var parentCategory = repository.findById(request.parentCategoryId())
                    .orElseThrow(()-> new NotfoundException("Parent category not found with id " + request.parentCategoryId()));
            category.setParentCategory(parentCategory);
        }
        if (repository.existsByName(request.name())) {
            throw new ResourceAlreadyExistException(
                    "Category name already exists: " + request.name()
            );
        }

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
        repository.save(category);
    }

    @Override
    public Page<CategoryResponse> findAll(
            Pageable pageable
    ) {

        return repository.findByIsDeletedFalse(pageable)
                .map(mapper::toResponse);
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

    @Override
    public List<CategoryResponse> findByParentCategoryId(String sortDirection) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");

        if ("desc".equalsIgnoreCase(sortDirection)) {
            sort = sort.descending();
        } else {
            sort = sort.ascending();
        }

        return repository.findByParentCategoryIsNull(sort)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}