package com.example.projet_java_5.Services;

import com.example.projet_java_5.DTO.Categories.CategoryRequestDTO;
import com.example.projet_java_5.DTO.Categories.CategoryResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Mappers.CategoryMapper;
import com.example.projet_java_5.Repositories.CategoryRepo;
import com.example.projet_java_5.entites.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepo repo;

    public CategoryService(CategoryRepo repo) {
        this.repo = repo;
    }

    public List<CategoryResponseDTO> getAll() {
        return repo.findAll().stream().map(CategoryMapper::toDTO).toList();
    }

    public CategoryResponseDTO getById(Long id) throws ResourceNotFoundException {
        Category category = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie non trouvée : " + id));
        return CategoryMapper.toDTO(category);
    }

    public CategoryResponseDTO create(CategoryRequestDTO dto) {
        if (repo.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Catégorie déjà existante : " + dto.getName());
        }
        return CategoryMapper.toDTO(repo.save(CategoryMapper.toEntity(dto)));
    }

    public CategoryResponseDTO update(Long id, CategoryRequestDTO dto) throws ResourceNotFoundException {
        Category category = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie non trouvée : " + id));

        if (repo.existsByNameAndIdNot(dto.getName(), id)) {
            throw new IllegalArgumentException("Catégorie déjà existante : " + dto.getName());
        }

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return CategoryMapper.toDTO(repo.save(category));
    }

    public void delete(Long id) throws ResourceNotFoundException {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Catégorie non trouvée : " + id);
        }
        if (repo.countProducts(id) > 0) {
            throw new IllegalArgumentException(
                    "Impossible de supprimer : la catégorie contient encore des produits");
        }
        repo.deleteById(id);
    }
}