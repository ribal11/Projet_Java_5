package com.example.projet_java_5.Strategy;

import com.example.projet_java_5.entites.Product;

import java.math.BigDecimal;

public interface ValuationStrategy {
    BigDecimal valueOf(Product product);
}
