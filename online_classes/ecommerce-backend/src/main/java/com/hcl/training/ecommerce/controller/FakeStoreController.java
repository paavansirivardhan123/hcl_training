package com.hcl.training.ecommerce.controller;

import com.hcl.training.ecommerce.dto.FakeStoreProductDto;
import com.hcl.training.ecommerce.dto.ProductResponse;
import com.hcl.training.ecommerce.service.FakeStoreService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fakestore")
public class FakeStoreController {

    private final FakeStoreService fakeStoreService;

    public FakeStoreController(FakeStoreService fakeStoreService) {
        this.fakeStoreService = fakeStoreService;
    }

    @GetMapping("/products")
    public ResponseEntity<List<FakeStoreProductDto>> getAllFakeStoreProducts() {
        return ResponseEntity.ok(fakeStoreService.getAllProducts());
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<FakeStoreProductDto> getFakeStoreProductById(@PathVariable Long id) {
        return ResponseEntity.ok(fakeStoreService.getProductById(id));
    }

    @GetMapping("/products/categories")
    public ResponseEntity<List<String>> getCategories() {
        return ResponseEntity.ok(fakeStoreService.getAllCategories());
    }

    @GetMapping("/products/category/{category}")
    public ResponseEntity<List<FakeStoreProductDto>> getProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(fakeStoreService.getProductsByCategory(category));
    }

    @PostMapping("/sync")
    public ResponseEntity<List<ProductResponse>> syncFakeStoreProducts() {
        List<ProductResponse> imported = fakeStoreService.syncProductsToLocalDb();
        return ResponseEntity.status(HttpStatus.CREATED).body(imported);
    }
}
