package com.example.projet_java_5.DTO.Products;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public class ProductResponseDTO {

    private Long id;
    private String name;
    private String sku;
    private BigDecimal price;
    private int quantity;
    private int lowStockThreshold;
    private boolean lowStock;
    private Long version;
    private Long categoryId;
    private String categoryName;
    private Set<Long> supplierIds;
    private List<String> supplierNames;
    private BigDecimal averageCost;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public int getLowStockThreshold() { return lowStockThreshold; }
    public void setLowStockThreshold(int lowStockThreshold) { this.lowStockThreshold = lowStockThreshold; }

    public boolean isLowStock() { return lowStock; }
    public void setLowStock(boolean lowStock) { this.lowStock = lowStock; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Set<Long> getSupplierIds() { return supplierIds; }
    public void setSupplierIds(Set<Long> supplierIds) { this.supplierIds = supplierIds; }

    public List<String> getSupplierNames() { return supplierNames; }
    public void setSupplierNames(List<String> supplierNames) { this.supplierNames = supplierNames; }

    public BigDecimal getAverageCost() { return averageCost; }
    public void setAverageCost(BigDecimal averageCost) { this.averageCost = averageCost; }
}