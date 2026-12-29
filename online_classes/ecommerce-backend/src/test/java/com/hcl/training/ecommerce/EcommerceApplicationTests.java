package com.hcl.training.ecommerce;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcl.training.ecommerce.dto.ProductRequest;
import com.hcl.training.ecommerce.model.Product;
import com.hcl.training.ecommerce.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestTemplate;

@SpringBootTest
@AutoConfigureMockMvc
class EcommerceApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private RestTemplate restTemplate;

    private MockRestServiceServer mockServer;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        mockServer = MockRestServiceServer.createServer(restTemplate);
    }

    @Test
    void createProduct_returns201Created() throws Exception {
        ProductRequest request = new ProductRequest(
                "Wireless Mouse",
                new BigDecimal("29.99"),
                "Ergonomic wireless mouse with USB-C",
                "electronics",
                "https://example.com/mouse.jpg",
                50
        );

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.title", is("Wireless Mouse")))
                .andExpect(jsonPath("$.price", is(29.99)))
                .andExpect(jsonPath("$.stock", is(50)));
    }

    @Test
    void createProduct_invalidInput_returns400WithFieldErrors() throws Exception {
        ProductRequest invalid = new ProductRequest(
                "",
                new BigDecimal("0.00"),
                "abc",
                "",
                null,
                -5
        );

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.fieldErrors.title").exists())
                .andExpect(jsonPath("$.fieldErrors.price").exists())
                .andExpect(jsonPath("$.fieldErrors.description").exists())
                .andExpect(jsonPath("$.fieldErrors.category").exists())
                .andExpect(jsonPath("$.fieldErrors.stock").exists());
    }

    @Test
    void getAllProducts_withPagination_returnsPagedResult() throws Exception {
        productRepository.saveAll(List.of(
                new Product("Item A", new BigDecimal("10.00"), "Description A", "books", null, 10),
                new Product("Item B", new BigDecimal("20.00"), "Description B", "books", null, 20),
                new Product("Item C", new BigDecimal("30.00"), "Description C", "electronics", null, 30)
        ));

        mockMvc.perform(get("/api/products")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sortBy", "price")
                        .param("sortDir", "desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(2)))
                .andExpect(jsonPath("$.content[0].title", is("Item C")))
                .andExpect(jsonPath("$.page", is(0)))
                .andExpect(jsonPath("$.size", is(2)))
                .andExpect(jsonPath("$.totalElements", is(3)))
                .andExpect(jsonPath("$.totalPages", is(2)));
    }

    @Test
    void getProductById_notFound_returns404() throws Exception {
        mockMvc.perform(get("/api/products/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", is("Product not found with id: 999")));
    }

    @Test
    void updateAndDeleteProduct_returns200() throws Exception {
        Product saved = productRepository.save(
                new Product("Old Keyboard", new BigDecimal("49.99"), "Mechanical keyboard", "electronics", null, 15)
        );

        ProductRequest updateRequest = new ProductRequest(
                "New Keyboard",
                new BigDecimal("59.99"),
                "Updated mechanical keyboard",
                "electronics",
                null,
                25
        );

        mockMvc.perform(put("/api/products/" + saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("New Keyboard")))
                .andExpect(jsonPath("$.price", is(59.99)));

        mockMvc.perform(delete("/api/products/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deleted", is(true)));

        mockMvc.perform(get("/api/products/" + saved.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void fakeStoreSync_importsProductsIntoLocalDb() throws Exception {
        String fakeStoreJson = """
                [
                  {
                    "id": 1,
                    "title": "Fjallraven Backpack",
                    "price": 109.95,
                    "description": "Your perfect pack for everyday use",
                    "category": "men's clothing",
                    "image": "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg",
                    "rating": { "rate": 3.9, "count": 120 }
                  }
                ]
                """;

        mockServer.expect(requestTo("https://fakestoreapi.com/products"))
                .andRespond(withSuccess(fakeStoreJson, MediaType.APPLICATION_JSON));

        mockMvc.perform(post("/api/fakestore/sync"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("Fjallraven Backpack")))
                .andExpect(jsonPath("$[0].stock", is(120)));

        mockServer.verify();
    }
}
