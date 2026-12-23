package com.example.projet_java_5.DTO.Products;

import com.example.projet_java_5.Validation.Sku.ValidSku;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Set;

public class ProductRequestDTO {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom doit avoir entre 2 et 100 caractères")
    private String name;

    @NotBlank(message = "Le SKU est obligatoire")
    @ValidSku
    private String sku;

    @NotNull(message = "Le prix est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être supérieur à 0")
    private BigDecimal price;

    @Min(value = 0, message = "La quantité initiale ne peut pas être négative")
    private int quantity;

    @Min(value = 0, message = "Le seuil ne peut pas être négatif")
    private int lowStockThreshold = 10;

    @NotNull(message = "La catégorie est obligatoire")
    private Long categoryId;

    private Set<Long> supplierIds;



    private Long version;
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

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public Set<Long> getSupplierIds() { return supplierIds; }
    public void setSupplierIds(Set<Long> supplierIds) { this.supplierIds = supplierIds; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }


}