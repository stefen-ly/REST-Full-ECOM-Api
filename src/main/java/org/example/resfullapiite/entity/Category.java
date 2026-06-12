package org.example.resfullapiite.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private boolean isDeleted = false;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}