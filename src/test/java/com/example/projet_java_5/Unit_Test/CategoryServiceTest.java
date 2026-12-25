package com.example.projet_java_5.Unit_Test;
import com.example.projet_java_5.DTO.Categories.CategoryResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Repositories.CategoryRepo;
import com.example.projet_java_5.Services.CategoryService;
import com.example.projet_java_5.entites.Category;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepo categoryRepo;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    public void testFindById() throws ResourceNotFoundException {
        Category category = new Category("chair", "high end");
        when(categoryRepo.findById(1L)).thenReturn(Optional.of(category));

        CategoryResponseDTO response = categoryService.getById(1L);
        assertNotNull(response);
        assertEquals("chair", response.getName());
        verify(categoryRepo).findById(1L);
    }


}
