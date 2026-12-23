package com.example.projet_java_5.Controllers;

import com.example.projet_java_5.DTO.Movements.StockMovementRequestDTO;
import com.example.projet_java_5.DTO.Movements.StockMovementResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Services.StockMovementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")

public class StockMovementController {

    private final StockMovementService service;

    public StockMovementController(StockMovementService service) {
        this.service = service;
    }

    @Operation(summary = "Lister tous les mouvements (du plus récent au plus ancien)")
    @GetMapping
    public List<StockMovementResponseDTO> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Récupérer un mouvement par son ID")
    @GetMapping("/{id}")
    public StockMovementResponseDTO getById(@PathVariable Long id) throws ResourceNotFoundException {
        return service.getById(id);
    }

    @Operation(summary = "Historique des mouvements d'un produit")
    @GetMapping("/product/{productId}")
    public List<StockMovementResponseDTO> getByProduct(@PathVariable Long productId) {
        return service.getByProduct(productId);
    }

    @Operation(summary = "Enregistrer une entrée (IN) ou une sortie (OUT) de stock")
    @PostMapping
    public ResponseEntity<StockMovementResponseDTO> record(@Valid @RequestBody StockMovementRequestDTO dto)
            throws ResourceNotFoundException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.record(dto));
    }
}