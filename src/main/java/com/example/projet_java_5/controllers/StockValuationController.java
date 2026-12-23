package com.example.projet_java_5.controllers;

import com.example.projet_java_5.DTO.Stock.StockValuationDTO;
import com.example.projet_java_5.Services.StockValuationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/stock")
@Tag(name = "Valorisation du stock", description = "Valeur totale du stock selon la méthode choisie")
public class StockValuationController {

    private final StockValuationService service;

    public StockValuationController(StockValuationService service) {
        this.service = service;
    }

    @Operation(summary = "Valeur totale du stock (méthode au choix : retail, estimatedCost)")
    @GetMapping("/value")
    public StockValuationDTO value(@RequestParam(defaultValue = "retail") String method) {
        return service.calculate(method);
    }

    @Operation(summary = "Lister les méthodes de valorisation disponibles")
    @GetMapping("/value/methods")
    public Set<String> methods() {
        return service.availableMethods();
    }
}