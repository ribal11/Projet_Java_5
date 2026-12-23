package com.example.projet_java_5.Services;

import com.example.projet_java_5.DTO.Products.ProductRequestDTO;
import com.example.projet_java_5.DTO.Products.ProductResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Mappers.ProductMapper;
import com.example.projet_java_5.Repositories.CategoryRepo;
import com.example.projet_java_5.Repositories.ProductRepo;
import com.example.projet_java_5.Repositories.SupplierRepo;
import com.example.projet_java_5.entites.Category;
import com.example.projet_java_5.entites.Product;
import com.example.projet_java_5.entites.Supplier;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProductService {

    private final ProductRepo productRepo;
    private final CategoryRepo categoryRepo;
    private final SupplierRepo supplierRepo;

    public ProductService(ProductRepo productRepo, CategoryRepo categoryRepo, SupplierRepo supplierRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
        this.supplierRepo = supplierRepo;
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAll() {
        return productRepo.findAll().stream().map(ProductMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO getById(Long id) throws ResourceNotFoundException {
        return ProductMapper.toDTO(findProduct(id));
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> search(String keyword) {
        return productRepo.findByNameContainingIgnoreCase(keyword).stream()
                .map(ProductMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getLowStock() {
        return productRepo.findLowStock().stream().map(ProductMapper::toDTO).toList();
    }

    @Transactional(rollbackFor = Exception.class)
    public ProductResponseDTO create(ProductRequestDTO dto) throws ResourceNotFoundException {
        if (productRepo.existsBySku(dto.getSku())) {
            throw new IllegalArgumentException("SKU déjà utilisé : " + dto.getSku());
        }
        Product product = ProductMapper.toEntity(dto);
        product.setCategory(findCategory(dto.getCategoryId()));
        product.setSuppliers(findSuppliers(dto.getSupplierIds()));
        return ProductMapper.toDTO(productRepo.save(product));
    }

    @Transactional(rollbackFor = Exception.class)
    public ProductResponseDTO update(Long id, ProductRequestDTO dto) throws ResourceNotFoundException {
        Product product = findProduct(id);


        if (dto.getVersion() != null && !dto.getVersion().equals(product.getVersion())) {
            throw new ObjectOptimisticLockingFailureException(Product.class, id);
        }
        if (productRepo.existsBySkuAndIdNot(dto.getSku(), id)) {
            throw new IllegalArgumentException("SKU déjà utilisé : " + dto.getSku());
        }

        product.setName(dto.getName());
        product.setSku(dto.getSku());
        product.setPrice(dto.getPrice());
        product.setLowStockThreshold(dto.getLowStockThreshold());
        product.setCategory(findCategory(dto.getCategoryId()));
        product.setSuppliers(findSuppliers(dto.getSupplierIds()));


        return ProductMapper.toDTO(productRepo.saveAndFlush(product));
    }

    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) throws ResourceNotFoundException {
        Product product = findProduct(id);
        if (productRepo.countMovements(id) > 0) {
            throw new IllegalArgumentException(
                    "Impossible de supprimer : le produit a un historique de mouvements");
        }
        productRepo.delete(product);
    }

    private Product findProduct(Long id) throws ResourceNotFoundException {
        return productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit non trouvé : " + id));
    }

    private Category findCategory(Long categoryId) throws ResourceNotFoundException {
        return categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie non trouvée : " + categoryId));
    }

    private Set<Supplier> findSuppliers(Set<Long> ids) throws ResourceNotFoundException {
        if (ids == null || ids.isEmpty()) {
            return new HashSet<>();
        }
        List<Supplier> found = supplierRepo.findAllById(ids);
        if (found.size() != ids.size()) {
            throw new ResourceNotFoundException("Un ou plusieurs fournisseurs sont introuvables");
        }
        return new HashSet<>(found);
    }
}