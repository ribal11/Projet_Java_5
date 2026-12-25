package com.example.projet_java_5.Unit_Test;

import com.example.projet_java_5.DTO.Products.ProductRequestDTO;
import com.example.projet_java_5.DTO.Products.ProductResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Repositories.CategoryRepo;
import com.example.projet_java_5.Repositories.ProductRepo;
import com.example.projet_java_5.Repositories.SupplierRepo;
import com.example.projet_java_5.Services.ProductService;
import com.example.projet_java_5.entites.Category;
import com.example.projet_java_5.entites.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepo productRepo;

    @Mock
    private CategoryRepo categoryRepo;

    @Mock
    private SupplierRepo supplierRepo;

    @InjectMocks
    private ProductService productService;

    private Product buildProduct() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        Product product = new Product("Laptop", "SKU-001", new BigDecimal("1200.00"), 10, 5);
        product.setId(1L);
        product.setCategory(category);
        return product;
    }

    @Test
    void testGetById_Success() throws ResourceNotFoundException {
        Product product = buildProduct();
        when(productRepo.findById(1L)).thenReturn(Optional.of(product));

        ProductResponseDTO result = productService.getById(1L);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        verify(productRepo).findById(1L);
    }

    @Test
    void testGetById_NotFound() {
        when(productRepo.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> productService.getById(99L));
        verify(productRepo).findById(99L);
    }

    @Test
    void testCreate_Success() throws ResourceNotFoundException {
        ProductRequestDTO dto = new ProductRequestDTO();
        dto.setName("Laptop");
        dto.setSku("SKU-001");
        dto.setPrice(new BigDecimal("1200.00"));
        dto.setQuantity(10);
        dto.setLowStockThreshold(5);
        dto.setCategoryId(1L);
        dto.setSupplierIds(Set.of()); // avoids needing to mock supplierRepo.findAllById

        Product savedProduct = buildProduct();

        when(productRepo.existsBySku("SKU-001")).thenReturn(false);
        when(categoryRepo.findById(1L)).thenReturn(Optional.of(savedProduct.getCategory()));
        when(productRepo.save(any(Product.class))).thenReturn(savedProduct);

        ProductResponseDTO result = productService.create(dto);

        assertNotNull(result);
        assertEquals("SKU-001", result.getSku());
        verify(productRepo).existsBySku("SKU-001");
        verify(categoryRepo).findById(1L);
        verify(productRepo).save(any(Product.class));
    }

    @Test
    void testCreate_DuplicateSku() {
        ProductRequestDTO dto = new ProductRequestDTO();
        dto.setSku("SKU-001");
        when(productRepo.existsBySku("SKU-001")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> productService.create(dto));
        verify(productRepo, never()).save(any(Product.class));
    }

    @Test
    void testDelete_Success() throws ResourceNotFoundException {
        Product product = buildProduct();
        when(productRepo.findById(1L)).thenReturn(Optional.of(product));
        when(productRepo.countMovements(1L)).thenReturn(0L);

        productService.delete(1L);

        verify(productRepo).delete(product);
    }

    @Test
    void testDelete_WithMovements_ThrowsException() {
        Product product = buildProduct();
        when(productRepo.findById(1L)).thenReturn(Optional.of(product));
        when(productRepo.countMovements(1L)).thenReturn(3L);

        assertThrows(IllegalArgumentException.class, () -> productService.delete(1L));
        verify(productRepo, never()).delete(any(Product.class));
    }
}