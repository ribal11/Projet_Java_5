package com.example.projet_java_5.config;


import com.example.projet_java_5.Factory.Policy.BackorderStockPolicy;
import com.example.projet_java_5.Factory.Policy.StockPolicy;
import com.example.projet_java_5.Factory.Policy.StrictStockPolicy;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StockPolicyConfig {

    @Bean
    @ConditionalOnProperty(name = "stock.policy", havingValue = "strict", matchIfMissing = true)
    public StockPolicy strictStockPolicy() {
        return new StrictStockPolicy();
    }

    @Bean
    @ConditionalOnProperty(name = "stock.policy", havingValue = "backorder")
    public StockPolicy backorderStockPolicy() {
        return new BackorderStockPolicy();
    }
}