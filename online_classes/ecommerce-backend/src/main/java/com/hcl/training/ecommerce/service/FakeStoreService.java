package com.hcl.training.ecommerce.service;

import com.hcl.training.ecommerce.dto.FakeStoreProductDto;
import com.hcl.training.ecommerce.dto.ProductResponse;
import com.hcl.training.ecommerce.exception.ExternalServiceException;
import com.hcl.training.ecommerce.exception.ResourceNotFoundException;
import com.hcl.training.ecommerce.model.Product;
import com.hcl.training.ecommerce.repository.ProductRepository;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class FakeStoreService {

    private final RestTemplate restTemplate;
    private final ProductRepository productRepository;
    private final String baseUrl;

    public FakeStoreService(
            RestTemplate restTemplate,
            ProductRepository productRepository,
            @Value("${fakestore.api.base-url:https://fakestoreapi.com}") String baseUrl
    ) {
        this.restTemplate = restTemplate;
        this.productRepository = productRepository;
        this.baseUrl = baseUrl;
    }

    public List<FakeStoreProductDto> getAllProducts() {
        try {
            FakeStoreProductDto[] response = restTemplate.getForObject(
                    baseUrl + "/products",
                    FakeStoreProductDto[].class
            );
            return response == null ? Collections.emptyList() : Arrays.asList(response);
        } catch (RestClientException ex) {
            throw new ExternalServiceException("Failed to fetch products from FakeStore API", ex);
        }
    }

    public FakeStoreProductDto getProductById(Long id) {
        try {
            FakeStoreProductDto product = restTemplate.getForObject(
                    baseUrl + "/products/{id}",
                    FakeStoreProductDto.class,
                    id
            );
            if (product == null || product.getId() == null) {
                throw new ResourceNotFoundException("FakeStore product not found with id: " + id);
            }
            return product;
        } catch (ResourceNotFoundException ex) {
            throw ex;
        } catch (RestClientException ex) {
            throw new ExternalServiceException("Failed to fetch product " + id + " from FakeStore API", ex);
        }
    }

    public List<String> getAllCategories() {
        try {
            String[] categories = restTemplate.getForObject(
                    baseUrl + "/products/categories",
                    String[].class
            );
            return categories == null ? Collections.emptyList() : Arrays.asList(categories);
        } catch (RestClientException ex) {
            throw new ExternalServiceException("Failed to fetch categories from FakeStore API", ex);
        }
    }

    public List<FakeStoreProductDto> getProductsByCategory(String category) {
        try {
            FakeStoreProductDto[] response = restTemplate.getForObject(
                    baseUrl + "/products/category/{category}",
                    FakeStoreProductDto[].class,
                    category
            );
            return response == null ? Collections.emptyList() : Arrays.asList(response);
        } catch (RestClientException ex) {
            throw new ExternalServiceException("Failed to fetch category '" + category + "' from FakeStore API", ex);
        }
    }

    @Transactional
    public List<ProductResponse> syncProductsToLocalDb() {
        List<FakeStoreProductDto> remoteProducts = getAllProducts();
        List<Product> entities = remoteProducts.stream()
                .map(dto -> new Product(
                        truncate(dto.getTitle(), 150),
                        dto.getPrice(),
                        truncate(dto.getDescription(), 1000),
                        truncate(dto.getCategory(), 80),
                        truncate(dto.getImage(), 500),
                        dto.getRating() != null && dto.getRating().getCount() != null ? dto.getRating().getCount() : 10
                ))
                .toList();

        return productRepository.saveAll(entities).stream()
                .map(ProductResponse::fromEntity)
                .toList();
    }

    private String truncate(String value, int maxLength) {
        if (value == null) {
            return "";
        }
        return value.length() <= maxLength ? value : value.substring(0, maxLength);
    }
}
