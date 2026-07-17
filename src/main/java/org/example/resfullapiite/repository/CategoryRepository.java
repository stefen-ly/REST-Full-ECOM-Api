package org.example.resfullapiite.repository;

import org.example.resfullapiite.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);

    Optional<Category> findByIdAndIsDeletedFalse(Long id);

    List<Category> findByIsDeletedFalse();

    Page<Category> findByIsDeletedFalse(Pageable pageable);

    Page<Category>
    findByIsDeletedFalseAndNameContainingIgnoreCaseOrIsDeletedFalseAndDescriptionContainingIgnoreCase(
            String name,
            String description,
            Pageable pageable
    );

    List<Category> findByParentCategoryIsNull(Sort sort);
}