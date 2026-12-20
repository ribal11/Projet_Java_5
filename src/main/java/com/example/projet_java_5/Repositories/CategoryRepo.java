package com.example.projet_java_5.Repositories;

import com.example.projet_java_5.entites.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long> {


    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
    Optional<Category> findByName(String name);


    @Query("SELECT COUNT(p) FROM Product p WHERE p.category.id = :categoryId")
    long countProducts(@Param("categoryId") Long categoryId);
}