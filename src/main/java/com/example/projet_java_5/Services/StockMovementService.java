package com.example.projet_java_5.Services;

import com.example.projet_java_5.DTO.Movements.StockMovementRequestDTO;
import com.example.projet_java_5.DTO.Movements.StockMovementResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Factory.Policy.StockPolicy;
import com.example.projet_java_5.Mappers.StockMovementMapper;
import com.example.projet_java_5.Repositories.ProductRepo;
import com.example.projet_java_5.Repositories.StockMovementRepo;
import com.example.projet_java_5.entites.Product;
import com.example.projet_java_5.entites.StockMovement;
import com.example.projet_java_5.enums.MovementType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class StockMovementService {

    private final StockMovementRepo movementRepo;
    private final ProductRepo productRepo;
    private final StockPolicy stockPolicy;

    public StockMovementService(StockMovementRepo movementRepo, ProductRepo productRepo,
                                StockPolicy stockPolicy) {
        this.movementRepo = movementRepo;
        this.productRepo = productRepo;
        this.stockPolicy = stockPolicy;
    }

    @Transactional(readOnly = true)
    public List<StockMovementResponseDTO> getAll() {
        return movementRepo.findAllByOrderByMovementDateDesc().stream()
                .map(StockMovementMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public StockMovementResponseDTO getById(Long id) throws ResourceNotFoundException {
        StockMovement movement = movementRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mouvement non trouvé : " + id));
        return StockMovementMapper.toDTO(movement);
    }

    @Transactional(readOnly = true)
    public List<StockMovementResponseDTO> getByProduct(Long productId) {
        return movementRepo.findByProductIdOrderByMovementDateDesc(productId).stream()
                .map(StockMovementMapper::toDTO).toList();
    }

    @Transactional(rollbackFor = Exception.class)
    public StockMovementResponseDTO record(StockMovementRequestDTO dto) throws ResourceNotFoundException {


        Product product = productRepo.findByIdWithPessimisticLock(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Produit non trouvé : " + dto.getProductId()));

        StockMovement movement = StockMovementMapper.toEntity(dto, product);

        if (dto.getMovementType() == MovementType.OUT) {
            stockPolicy.checkOut(product, dto.getQuantity());
            product.setQuantity(product.getQuantity() - dto.getQuantity());
            movement.setUnitCost(null);
        } else {
            // weighted average cost (CUMP)
            int oldQty = Math.max(0, product.getQuantity());
            BigDecimal oldValue = product.getAverageCost().multiply(BigDecimal.valueOf(oldQty));
            BigDecimal inValue = dto.getUnitCost().multiply(BigDecimal.valueOf(dto.getQuantity()));
            int totalQty = oldQty + dto.getQuantity();

            product.setAverageCost(oldValue.add(inValue)
                    .divide(BigDecimal.valueOf(totalQty), 2, RoundingMode.HALF_UP));
            product.setQuantity(product.getQuantity() + dto.getQuantity());
        }

        productRepo.save(product);
        return StockMovementMapper.toDTO(movementRepo.save(movement));
    }
}