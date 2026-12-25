package com.example.projet_java_5.Unit_Test;

import com.example.projet_java_5.DTO.Movements.StockMovementRequestDTO;
import com.example.projet_java_5.DTO.Movements.StockMovementResponseDTO;
import com.example.projet_java_5.Exceptions.ResourceNotFoundException;
import com.example.projet_java_5.Factory.Policy.StockPolicy;
import com.example.projet_java_5.Mappers.StockMovementMapper;
import com.example.projet_java_5.Repositories.ProductRepo;
import com.example.projet_java_5.Repositories.StockMovementRepo;
import com.example.projet_java_5.Services.StockMovementService;
import com.example.projet_java_5.entites.Product;
import com.example.projet_java_5.entites.StockMovement;
import com.example.projet_java_5.enums.MovementType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StockMovementServiceTest {

    @Mock
    private StockMovementRepo movementRepo;

    @Mock
    private ProductRepo productRepo;

    @Mock
    private StockPolicy stockPolicy;

    @InjectMocks
    private StockMovementService movementService;

    private Product buildProduct(int qty, String avgCost) {
        Product product = new Product("Laptop", "SKU-001", new BigDecimal("1200.00"), qty, 5);
        product.setId(1L);
        product.setAverageCost(new BigDecimal(avgCost));
        return product;
    }

    @Test
    void testRecord_In_UpdatesQuantityAndAverageCost() throws ResourceNotFoundException {

        Product product = buildProduct(10, "100.00");

        StockMovementRequestDTO dto = new StockMovementRequestDTO();
        dto.setProductId(1L);
        dto.setMovementType(MovementType.IN);
        dto.setQuantity(10);
        dto.setUnitCost(new BigDecimal("200.00"));

        when(productRepo.findByIdWithPessimisticLock(1L)).thenReturn(Optional.of(product));
        when(movementRepo.save(any(StockMovement.class))).thenReturn(StockMovementMapper.toEntity(dto,product));


        StockMovementResponseDTO result = movementService.record(dto);


        assertNotNull(result);
        assertEquals(20, product.getQuantity());
        assertEquals(new BigDecimal("150.00"), product.getAverageCost());
        verify(stockPolicy, never()).checkOut(any(), anyInt());
        verify(productRepo).save(product);
        verify(movementRepo).save(any(StockMovement.class));
    }

    @Test
    void testRecord_Out_Success() throws ResourceNotFoundException {
        // Arrange
        Product product = buildProduct(10, "100.00");

        StockMovementRequestDTO dto = new StockMovementRequestDTO();
        dto.setProductId(1L);
        dto.setMovementType(MovementType.OUT);
        dto.setQuantity(4);

        when(productRepo.findByIdWithPessimisticLock(1L)).thenReturn(Optional.of(product));
        when(movementRepo.save(any(StockMovement.class))).thenReturn(StockMovementMapper.toEntity(dto,product));


        StockMovementResponseDTO result = movementService.record(dto);


        assertNotNull(result);
        assertEquals(6, product.getQuantity());
        verify(stockPolicy).checkOut(product, 4);
        verify(productRepo).save(product);
        verify(movementRepo).save(any(StockMovement.class));
    }

    @Test
    void testRecord_Out_PolicyRejects_DoesNotSave() {
        // Arrange
        Product product = buildProduct(2, "100.00");

        StockMovementRequestDTO dto = new StockMovementRequestDTO();
        dto.setProductId(1L);
        dto.setMovementType(MovementType.OUT);
        dto.setQuantity(10);

        when(productRepo.findByIdWithPessimisticLock(1L)).thenReturn(Optional.of(product));
        doThrow(new IllegalArgumentException("Stock insuffisant"))
                .when(stockPolicy).checkOut(product, 10);


        assertThrows(IllegalArgumentException.class, () -> movementService.record(dto));
        assertEquals(2, product.getQuantity()); // quantity unchanged
        verify(productRepo, never()).save(any());
        verify(movementRepo, never()).save(any());
    }

    @Test
    void testRecord_ProductNotFound() {
        StockMovementRequestDTO dto = new StockMovementRequestDTO();
        dto.setProductId(99L);
        when(productRepo.findByIdWithPessimisticLock(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> movementService.record(dto));
        verify(movementRepo, never()).save(any());
    }
}