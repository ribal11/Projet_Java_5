package com.example.projet_java_5.Repositories;

import com.example.projet_java_5.entites.Supplier;
import com.example.projet_java_5.entites.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupplierRepo extends JpaRepository<Supplier, Long> {

    Optional<Supplier> findByName(String username);
    boolean existsByName(String username);

    @Query("SELECT COUNT(p) FROM Product p JOIN p.suppliers s WHERE s.id = :supplierId")
    long countProductsBySupplier(@Param("supplierId") Long supplierId);
}

