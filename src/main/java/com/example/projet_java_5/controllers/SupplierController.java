package com.example.projet_java_5.controllers;

import com.example.projet_java_5.DTO.Suppliers.SupplierReponseDTO;
import com.example.projet_java_5.DTO.Suppliers.SupplierRequestDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Services.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public ResponseEntity<List<SupplierReponseDTO>> getAll() {
        return ResponseEntity.ok(supplierService.getALl());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierReponseDTO> getById(@PathVariable Long id) throws ResourceNotFoundException {
        return ResponseEntity.ok(supplierService.getById(id));
    }

    @PostMapping
    public ResponseEntity<SupplierReponseDTO> create(@Valid @RequestBody SupplierRequestDTO dto) {
        SupplierReponseDTO created = supplierService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierReponseDTO> update(
            @PathVariable long id,
            @Valid @RequestBody SupplierRequestDTO dto) throws ResourceNotFoundException {
        return ResponseEntity.ok(supplierService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ResourceNotFoundException {
        supplierService.delete(id);
        return ResponseEntity.noContent().build();
    }
}