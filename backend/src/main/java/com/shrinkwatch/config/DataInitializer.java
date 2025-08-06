package com.shrinkwatch.config;

import com.shrinkwatch.models.Product;
import com.shrinkwatch.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize if no data exists
        if (productRepository.count() == 0) {
            initializeSampleData();
        }
    }
    
    private void initializeSampleData() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneMonthAgo = now.minusMonths(1);
        LocalDateTime twoMonthsAgo = now.minusMonths(2);
        
        // Sample products with different versions to demonstrate shrinkflation
        Product[] sampleProducts = {
            // Coca-Cola examples
            new Product("Coca-Cola Classic", "049000000000", "Version 1", 1.99, "330ml", "Tesco", twoMonthsAgo),
            new Product("Coca-Cola Classic", "049000000001", "Version 2", 1.99, "300ml", "Tesco", oneMonthAgo),
            new Product("Coca-Cola Classic", "049000000002", "Version 3", 2.19, "300ml", "Tesco", now),
            
            // Doritos examples
            new Product("Doritos Nacho Cheese", "028400000000", "Version 1", 3.99, "275g", "Sainsbury's", twoMonthsAgo),
            new Product("Doritos Nacho Cheese", "028400000001", "Version 2", 3.99, "240g", "Sainsbury's", oneMonthAgo),
            new Product("Doritos Nacho Cheese", "028400000002", "Version 3", 4.29, "240g", "Sainsbury's", now),
            
            // Oreo examples
            new Product("Oreo Original", "044000000000", "Version 1", 4.49, "405g", "Asda", twoMonthsAgo),
            new Product("Oreo Original", "044000000001", "Version 2", 4.49, "354g", "Asda", oneMonthAgo),
            new Product("Oreo Original", "044000000002", "Version 3", 4.79, "354g", "Asda", now),
            
            // Pringles examples
            new Product("Pringles Original", "038000000000", "Version 1", 2.99, "147g", "Boots", twoMonthsAgo),
            new Product("Pringles Original", "038000000001", "Version 2", 2.99, "136g", "Boots", oneMonthAgo),
            new Product("Pringles Original", "038000000002", "Version 3", 3.29, "136g", "Boots", now),
            
            // Snickers examples
            new Product("Snickers Bar", "040000000000", "Version 1", 1.29, "53g", "Co-op", twoMonthsAgo),
            new Product("Snickers Bar", "040000000001", "Version 2", 1.29, "45g", "Co-op", oneMonthAgo),
            new Product("Snickers Bar", "040000000002", "Version 3", 1.49, "45g", "Co-op", now),
            
            // Gatorade examples
            new Product("Gatorade Orange", "052000000000", "Version 1", 1.49, "946ml", "Morrisons", twoMonthsAgo),
            new Product("Gatorade Orange", "052000000001", "Version 2", 1.49, "828ml", "Morrisons", oneMonthAgo),
            new Product("Gatorade Orange", "052000000002", "Version 3", 1.69, "828ml", "Morrisons", now),
            
            // Cheerios examples
            new Product("Cheerios Original", "016000000000", "Version 1", 3.99, "510g", "Waitrose", twoMonthsAgo),
            new Product("Cheerios Original", "016000000001", "Version 2", 3.99, "453g", "Waitrose", oneMonthAgo),
            new Product("Cheerios Original", "016000000002", "Version 3", 4.29, "453g", "Waitrose", now),
            
            // Ben & Jerry's examples
            new Product("Ben & Jerry's Vanilla", "076200000000", "Version 1", 5.99, "454g", "Ocado", twoMonthsAgo),
            new Product("Ben & Jerry's Vanilla", "076200000001", "Version 2", 5.99, "397g", "Ocado", oneMonthAgo),
            new Product("Ben & Jerry's Vanilla", "076200000002", "Version 3", 6.49, "397g", "Ocado", now)
        };
        
        productRepository.saveAll(Arrays.asList(sampleProducts));
        System.out.println("Sample data initialized with " + sampleProducts.length + " products");
    }
} 