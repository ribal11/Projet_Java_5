package com.example.projet_java_5.Strategy;

import com.example.projet_java_5.entites.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("averageCost")
public class AverageCostValuation implements ValuationStrategy {

    @Override
    public BigDecimal valueOf(Product product) {
        int units = Math.max(0, product.getQuantity());
        return product.getAverageCost().multiply(BigDecimal.valueOf(units));
    }
}