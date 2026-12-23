package com.example.projet_java_5.Factory.Policy;

import com.example.projet_java_5.Exceptions.InsufficientStockException;
import com.example.projet_java_5.entites.Product;

public class BackorderStockPolicy implements StockPolicy {

    private static final int MAX_BACKORDER = 50;

    @Override
    public void checkOut(Product product, int quantity) {
        if (product.getQuantity() - quantity < -MAX_BACKORDER) {
            throw new InsufficientStockException("Limite de précommande dépassée pour "
                    + product.getName() + " (maximum " + MAX_BACKORDER + ")");
        }
    }
}
