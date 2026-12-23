package com.example.projet_java_5.Strategy;

import com.example.projet_java_5.entites.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("retail")                        // the bean name becomes the key in the Map
public class RetailValuation implements ValuationStrategy {

    @Override
    public BigDecimal valueOf(Product product) {
        int units = Math.max(0, product.getQuantity());     // negative (backorder) stock has no value
        return product.getPrice().multiply(BigDecimal.valueOf(units));
    }
}
