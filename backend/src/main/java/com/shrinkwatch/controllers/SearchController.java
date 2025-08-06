package com.shrinkwatch.controllers;

import com.shrinkwatch.models.Product;
import com.shrinkwatch.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/search")
public class SearchController {
    
    @Autowired
    private ProductRepository productRepository;
    
    // Get all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return ResponseEntity.ok(products);
    }
    
    // Search products by name or barcode
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String query) {
        List<Product> products = productRepository.searchByNameOrBarcode(query);
        return ResponseEntity.ok(products);
    }
    
    // Get autocomplete suggestions for product names
    @GetMapping("/suggestions/names")
    public ResponseEntity<List<String>> getProductNameSuggestions() {
        List<String> names = productRepository.findAllProductNames();
        return ResponseEntity.ok(names);
    }
    
    // Get autocomplete suggestions for barcodes
    @GetMapping("/suggestions/barcodes")
    public ResponseEntity<List<String>> getBarcodeSuggestions() {
        List<String> barcodes = productRepository.findAllBarcodes();
        return ResponseEntity.ok(barcodes);
    }
    
    // Get product details by name (all versions)
    @GetMapping("/product/{name}")
    public ResponseEntity<Map<String, Object>> getProductDetails(@PathVariable String name) {
        List<Product> versions = productRepository.findByNameOrderByTimestampDesc(name);
        
        if (versions.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Map<String, Object> productDetails = new HashMap<>();
        productDetails.put("name", name);
        productDetails.put("barcode", versions.get(0).getBarcode());
        productDetails.put("versions", versions);
        
        return ResponseEntity.ok(productDetails);
    }
    
    // Get product by barcode
    @GetMapping("/barcode/{barcode}")
    public ResponseEntity<Product> getProductByBarcode(@PathVariable String barcode) {
        Product product = productRepository.findByBarcode(barcode);
        
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(product);
    }
} 