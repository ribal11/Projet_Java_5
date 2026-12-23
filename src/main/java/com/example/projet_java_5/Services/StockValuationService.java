package com.example.projet_java_5.Services;

import com.example.projet_java_5.DTO.Stock.StockValuationDTO;
import com.example.projet_java_5.Repositories.ProductRepo;
import com.example.projet_java_5.Strategy.ValuationStrategy;
import com.example.projet_java_5.entites.Product;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class StockValuationService {

    private final ProductRepo productRepo;
    private final Map<String, ValuationStrategy> strategies;   // Spring fills it: bean name -> implementation

    public StockValuationService(ProductRepo productRepo, Map<String, ValuationStrategy> strategies) {
        this.productRepo = productRepo;
        this.strategies = strategies;
    }

    public Set<String> availableMethods() {
        return strategies.keySet();
    }

    @Transactional(readOnly = true)
    public StockValuationDTO calculate(String method) {
        ValuationStrategy strategy = strategies.get(method);       // the user's choice, at runtime


        List<Product> products = productRepo.findAll();

        BigDecimal total = products.stream()
                .map(strategy::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        long units = products.stream().mapToLong(p -> Math.max(0, p.getQuantity())).sum();

        return new StockValuationDTO(method, total, products.size(), units);
    }
}