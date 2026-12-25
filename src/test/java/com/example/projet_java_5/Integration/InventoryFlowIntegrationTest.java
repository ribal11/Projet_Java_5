package com.example.projet_java_5.Integration;

import com.example.projet_java_5.DTO.Categories.CategoryRequestDTO;
import com.example.projet_java_5.DTO.Movements.StockMovementRequestDTO;
import com.example.projet_java_5.DTO.Products.ProductRequestDTO;
import com.example.projet_java_5.DTO.Suppliers.SupplierRequestDTO;
import com.example.projet_java_5.enums.MovementType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import java.math.BigDecimal;
import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional // rolls back all test inserts automatically when the test finishes
class InventoryFlowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    @WithMockUser(username = "ribal", roles = {"ADMIN"})
    void testFullFlow_CategorySupplierProductMovementCalculate() throws Exception {


        CategoryRequestDTO categoryDto = new CategoryRequestDTO();
        categoryDto.setName("Electronics");
        categoryDto.setDescription("Tech devices");

        MvcResult categoryResult = mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(categoryDto)))
                .andExpect(status().isCreated()) // change to isOk() if your controller returns 200
                .andReturn();

        Long categoryId = extractId(categoryResult);


        SupplierRequestDTO supplierDto = new SupplierRequestDTO(
                "Acme Corp",
                "contact@acme.com",
                "01234567"
        );

        MvcResult supplierResult = mockMvc.perform(post("/api/suppliers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(supplierDto)))
                .andExpect(status().isCreated())
                .andReturn();

        Long supplierId = extractId(supplierResult);


        ProductRequestDTO productDto = new ProductRequestDTO();
        productDto.setName("Laptop Pro");
        productDto.setSku("SKU-9001"); // make sure this matches your @ValidSku regex
        productDto.setPrice(new BigDecimal("1200.00"));
        productDto.setQuantity(10);
        productDto.setLowStockThreshold(5);
        productDto.setCategoryId(categoryId);
        productDto.setSupplierIds(Set.of(supplierId));

        MvcResult productResult = mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Laptop Pro"))
                .andReturn();

        Long productId = extractId(productResult);


        StockMovementRequestDTO movementDto = new StockMovementRequestDTO();
        movementDto.setProductId(productId);
        movementDto.setMovementType(MovementType.IN);
        movementDto.setQuantity(5);
        movementDto.setReason("Initial restock");
        movementDto.setUnitCost(new BigDecimal("1000.00"));

        mockMvc.perform(post("/api/movements")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(movementDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.quantity").value(5));


        mockMvc.perform(get("/api/stock/value/methods")
                        .param("productId", String.valueOf(productId)))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }

    private Long extractId(MvcResult result) throws Exception {
        String body = result.getResponse().getContentAsString();
        JsonNode json = objectMapper.readTree(body);
        return json.get("id").asLong();
    }
}