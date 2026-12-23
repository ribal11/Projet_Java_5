package com.example.projet_java_5.controllers;

import com.example.projet_java_5.DTO.Products.ProductRequestDTO;
import com.example.projet_java_5.DTO.Products.ProductResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")

public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Operation(summary = "Lister tous les produits")
    @GetMapping
    public List<ProductResponseDTO> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Rechercher des produits par nom")
    @GetMapping("/search")
    public List<ProductResponseDTO> search(@RequestParam String q) {
        return service.search(q);
    }

    @Operation(summary = "Produits dont le stock est sous le seuil")
    @GetMapping("/low-stock")
    public List<ProductResponseDTO> lowStock() {
        return service.getLowStock();
    }

    @Operation(summary = "Récupérer un produit par son ID")
    @GetMapping("/{id}")
    public ProductResponseDTO getById(@PathVariable Long id) throws ResourceNotFoundException {
        return service.getById(id);
    }

    @Operation(summary = "Créer un produit")
    @PostMapping
    public ResponseEntity<ProductResponseDTO> create(@Valid @RequestBody ProductRequestDTO dto)
            throws ResourceNotFoundException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @Operation(summary = "Modifier un produit")
    @PutMapping("/{id}")
    public ProductResponseDTO update(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO dto)
            throws ResourceNotFoundException {
        return service.update(id, dto);
    }

    @Operation(summary = "Supprimer un produit")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ResourceNotFoundException {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}