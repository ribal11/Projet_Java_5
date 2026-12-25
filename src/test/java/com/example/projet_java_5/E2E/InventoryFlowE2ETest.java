package com.example.projet_java_5.E2E;

import com.example.projet_java_5.DTO.Categories.CategoryRequestDTO;
import com.example.projet_java_5.DTO.Movements.StockMovementRequestDTO;
import com.example.projet_java_5.DTO.Products.ProductRequestDTO;
import com.example.projet_java_5.DTO.Suppliers.SupplierRequestDTO;
import com.example.projet_java_5.enums.MovementType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InventoryFlowE2ETest {

    @LocalServerPort
    private int port;

    private RestClient restClient;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        restClient = RestClient.create("http://localhost:" + port);
    }

    @Test
    void testFullFlow_EndToEnd() throws Exception {

        String token = obtainJwtToken();
        String bearer = "Bearer " + token;


        CategoryRequestDTO categoryDto = new CategoryRequestDTO();
        categoryDto.setName("E2E Electronics");
        categoryDto.setDescription("Tech devices");

        ResponseEntity<String> categoryRes = restClient.post()
                .uri("/api/categories")
                .header("Authorization", bearer)
                .contentType(MediaType.APPLICATION_JSON)
                .body(categoryDto)
                .retrieve()
                .toEntity(String.class);

        assertThat(categoryRes.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long categoryId = extractId(categoryRes.getBody());


        SupplierRequestDTO supplierDto = new SupplierRequestDTO(
                "E2E Acme Corp",
                "e2e@acme.com",
                "01234567"
        );

        ResponseEntity<String> supplierRes = restClient.post()
                .uri("/api/suppliers")
                .header("Authorization", bearer)
                .contentType(MediaType.APPLICATION_JSON)
                .body(supplierDto)
                .retrieve()
                .toEntity(String.class);

        assertThat(supplierRes.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long supplierId = extractId(supplierRes.getBody());


        ProductRequestDTO productDto = new ProductRequestDTO();
        productDto.setName("Laptop Pro E2E");
        productDto.setSku("SKU-9901");
        productDto.setPrice(new BigDecimal("1200.00"));
        productDto.setQuantity(10);
        productDto.setLowStockThreshold(5);
        productDto.setCategoryId(categoryId);
        productDto.setSupplierIds(Set.of(supplierId));

        ResponseEntity<String> productRes = restClient.post()
                .uri("/api/products")
                .header("Authorization", bearer)
                .contentType(MediaType.APPLICATION_JSON)
                .body(productDto)
                .retrieve()
                .toEntity(String.class);

        assertThat(productRes.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long productId = extractId(productRes.getBody());


        StockMovementRequestDTO movementDto = new StockMovementRequestDTO();
        movementDto.setProductId(productId);
        movementDto.setMovementType(MovementType.IN);
        movementDto.setQuantity(5);
        movementDto.setReason("Initial E2E restock");
        movementDto.setUnitCost(new BigDecimal("1000.00"));

        ResponseEntity<String> movementRes = restClient.post()
                .uri("/api/movements")
                .header("Authorization", bearer)
                .contentType(MediaType.APPLICATION_JSON)
                .body(movementDto)
                .retrieve()
                .toEntity(String.class);

        assertThat(movementRes.getStatusCode()).isEqualTo(HttpStatus.CREATED);


    }

    private String obtainJwtToken() throws Exception {
        String loginBody = """
                {
                  "username": "ribal",
                  "password": "123456"
                }
                """;

        ResponseEntity<String> loginRes = restClient.post()
                .uri("api/auth/authenticate")
                .contentType(MediaType.APPLICATION_JSON)
                .body(loginBody)
                .retrieve()
                .toEntity(String.class);

        assertThat(loginRes.getStatusCode()).isEqualTo(HttpStatus.OK);
        JsonNode json = objectMapper.readTree(loginRes.getBody());
        return json.get("token").asText(); // adjust if named "jwt" or "accessToken"
    }

    private Long extractId(String body) throws Exception {
        return objectMapper.readTree(body).get("id").asLong();
    }
}