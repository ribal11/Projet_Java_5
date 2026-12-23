package com.example.projet_java_5.Mappers;

import com.example.projet_java_5.DTO.Products.ProductRequestDTO;
import com.example.projet_java_5.DTO.Products.ProductResponseDTO;
import com.example.projet_java_5.entites.Product;
import com.example.projet_java_5.entites.Supplier;

import java.util.stream.Collectors;

public class ProductMapper {

    // category and suppliers are resolved in the service (as in the course, slide 16)
    public static Product toEntity(ProductRequestDTO dto) {
        if (dto == null) return null;
        return new Product(dto.getName(), dto.getSku(), dto.getPrice(),
                dto.getQuantity(), dto.getLowStockThreshold());
    }

    // must be called inside a transaction: it reads the lazy category and suppliers
    public static ProductResponseDTO toDTO(Product product) {
        if (product == null) return null;
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setSku(product.getSku());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setLowStockThreshold(product.getLowStockThreshold());
        dto.setLowStock(product.getQuantity() <= product.getLowStockThreshold());
        dto.setVersion(product.getVersion());
        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
            dto.setCategoryName(product.getCategory().getName());
        }
        dto.setSupplierIds(product.getSuppliers().stream()
                .map(Supplier::getId).collect(Collectors.toSet()));
        dto.setSupplierNames(product.getSuppliers().stream()
                .map(Supplier::getName).sorted().toList());
        dto.setAverageCost(product.getAverageCost());
        return dto;
    }
}