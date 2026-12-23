package com.example.projet_java_5.Repositories;

import com.example.projet_java_5.entites.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockMovementRepo extends JpaRepository<StockMovement, Long> {

    List<StockMovement> findAllByOrderByMovementDateDesc();

    List<StockMovement> findByProductIdOrderByMovementDateDesc(Long productId);
}