package com.example.projet_java_5.Factory.Policy;

import com.example.projet_java_5.entites.Product;

public interface StockPolicy {
    void checkOut(Product product, int quantity);   // throws if the OUT is not allowed
}
