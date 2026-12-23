package com.example.projet_java_5.DTO.Stock;

import java.math.BigDecimal;

public record StockValuationDTO(String method, BigDecimal totalValue, int productCount, long totalUnits) {}