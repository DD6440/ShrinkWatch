package com.shrinkwatch.repositories;

import com.shrinkwatch.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Find products by name (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);
    
    // Find product by barcode
    Product findByBarcode(String barcode);
    
    // Find all products with the same name (different versions)
    List<Product> findByNameOrderByTimestampDesc(String name);
    
    // Search by name or barcode
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR p.barcode LIKE CONCAT('%', :searchTerm, '%')")
    List<Product> searchByNameOrBarcode(@Param("searchTerm") String searchTerm);
    
    // Get unique product names for autocomplete
    @Query("SELECT DISTINCT p.name FROM Product p ORDER BY p.name")
    List<String> findAllProductNames();
    
    // Get unique barcodes for autocomplete
    @Query("SELECT DISTINCT p.barcode FROM Product p ORDER BY p.barcode")
    List<String> findAllBarcodes();
} 