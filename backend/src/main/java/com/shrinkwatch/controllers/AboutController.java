package com.shrinkwatch.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/about")
public class AboutController {
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAboutInfo() {
        Map<String, Object> aboutInfo = new HashMap<>();
        
        aboutInfo.put("projectName", "ShrinkWatch - Product Shrinkflation Tracker");
        aboutInfo.put("description", "A comprehensive tool designed to track and monitor product shrinkflation - the practice of reducing product sizes while maintaining or increasing prices. Our platform helps consumers stay informed about changes in product packaging and pricing.");
        aboutInfo.put("goals", new String[]{
            "Provide transparent tracking of product size and price changes",
            "Help consumers make informed purchasing decisions",
            "Create awareness about shrinkflation practices",
            "Build a comprehensive database of product history"
        });
        aboutInfo.put("features", new String[]{
            "Search products by name or barcode",
            "View complete product history and versions",
            "Track price and size changes over time",
            "Compare different product versions"
        });
        
        return ResponseEntity.ok(aboutInfo);
    }
} 