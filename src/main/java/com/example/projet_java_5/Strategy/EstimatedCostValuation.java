package com.example.projet_java_5.Strategy;

import com.example.projet_java_5.entites.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component("estimatedCost")
public class EstimatedCostValuation implements ValuationStrategy {

    private final BigDecimal costRatio;

    public EstimatedCostValuation(@Value("${stock.valuation.cost-ratio:0.70}") BigDecimal costRatio) {
        this.costRatio = costRatio;
    }

    @Override
    public BigDecimal valueOf(Product product) {
        int units = Math.max(0, product.getQuantity());
        return product.getPrice()
                .multiply(BigDecimal.valueOf(units))
                .multiply(costRatio)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
