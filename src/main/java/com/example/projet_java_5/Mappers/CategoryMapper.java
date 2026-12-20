package com.example.projet_java_5.Mappers;

import com.example.projet_java_5.DTO.Categories.CategoryRequestDTO;
import com.example.projet_java_5.DTO.Categories.CategoryResponseDTO;
import com.example.projet_java_5.entites.Category;

public class CategoryMapper {

    public static Category toEntity(CategoryRequestDTO dto) {
        if (dto == null) return null;
        return new Category(dto.getName(), dto.getDescription());
    }

    public static CategoryResponseDTO toDTO(Category category) {
        if (category == null) return null;
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }
}