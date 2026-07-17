package org.example.resfullapiite.repository;

import org.example.resfullapiite.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByNameAndIsDeletedFalse(String name);

    boolean existsByNameAndIdNot(String name, Long id);

    Optional<Product> findByIdAndIsDeletedFalse(Long id);

    List<Product> findByIsDeletedFalse();

    Page<Product> findByIsDeletedFalse(Pageable pageable);

    Page<Product> findByIsDeletedFalseAndNameContainingIgnoreCaseOrIsDeletedFalseAndDescriptionContainingIgnoreCase(
            String name,
            String description,
            Pageable pageable
    );
}