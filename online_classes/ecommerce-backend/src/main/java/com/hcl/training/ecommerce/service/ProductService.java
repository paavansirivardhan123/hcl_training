package com.hcl.training.ecommerce.service;

import com.hcl.training.ecommerce.dto.PagedResponse;
import com.hcl.training.ecommerce.dto.ProductRequest;
import com.hcl.training.ecommerce.dto.ProductResponse;
import com.hcl.training.ecommerce.exception.ResourceNotFoundException;
import com.hcl.training.ecommerce.model.Product;
import com.hcl.training.ecommerce.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        applyRequest(product, request);
        Product saved = productRepository.save(product);
        return ProductResponse.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public PagedResponse<ProductResponse> getAllProducts(
            int page,
            int size,
            String sortBy,
            String sortDir,
            String category
    ) {
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDir) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<Product> productPage = (category != null && !category.isBlank())
                ? productRepository.findByCategoryIgnoreCase(category.trim(), pageable)
                : productRepository.findAll(pageable);

        return PagedResponse.fromPage(productPage.map(ProductResponse::fromEntity));
    }

    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = findProductOrThrow(id);
        return ProductResponse.fromEntity(product);
    }

    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product existing = findProductOrThrow(id);
        applyRequest(existing, request);
        Product updated = productRepository.save(existing);
        return ProductResponse.fromEntity(updated);
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product existing = findProductOrThrow(id);
        productRepository.delete(existing);
    }

    private Product findProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    private void applyRequest(Product product, ProductRequest request) {
        product.setTitle(request.getTitle().trim());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription().trim());
        product.setCategory(request.getCategory().trim());
        product.setImageUrl(request.getImageUrl());
        product.setStock(request.getStock());
    }
}
