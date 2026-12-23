package com.example.projet_java_5.entites;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private int lowStockThreshold = 10;

    @Column(precision = 10, scale = 2)
    private BigDecimal averageCost = BigDecimal.ZERO;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;


     @ManyToMany
     @JoinTable(name = "product_supplier",
             joinColumns = @JoinColumn(name = "product_id"),
             inverseJoinColumns = @JoinColumn(name = "supplier_id"))
     private Set<Supplier> suppliers = new HashSet<>();


     @OneToMany(mappedBy = "product")
     private List<StockMovement> movements = new ArrayList<>();

    public Product() {}

    public Product(String name, String sku, BigDecimal price, int quantity, int lowStockThreshold) {
        this.name = name;
        this.sku = sku;
        this.price = price;
        this.quantity = quantity;
        this.lowStockThreshold = lowStockThreshold;
    }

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

    public BigDecimal getAverageCost() {
        return averageCost == null ? BigDecimal.ZERO : averageCost;
    }
    public void setAverageCost(BigDecimal averageCost) { this.averageCost = averageCost; }

    public Long getVersion() { return version; }          // no setter: Hibernate manages it

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Set<Supplier> getSuppliers() {
        return suppliers;
    }

    public void setSuppliers(Set<Supplier> suppliers) {
        this.suppliers = suppliers;
    }
}