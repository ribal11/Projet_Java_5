package com.example.projet_java_5.Factory.Policy;

import com.example.projet_java_5.Exceptions.InsufficientStockException;
import com.example.projet_java_5.entites.Product;

public class StrictStockPolicy implements StockPolicy {

    @Override
    public void checkOut(Product product, int quantity) {
        if (quantity > product.getQuantity()) {
            throw new InsufficientStockException("Stock insuffisant pour " + product.getName()
                    + " : disponible " + product.getQuantity() + ", demandé " + quantity);
        }
    }
}
