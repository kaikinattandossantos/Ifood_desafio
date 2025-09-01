package com.base.demo.service;

import com.base.demo.model.product.Product;
import com.base.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    
    public Optional<Product> findById(String id) {
        return productRepository.findById(id);
    }
    
    public Product save(Product product) {
        return productRepository.save(product);
    }
    
    public void deleteById(String id) {
        productRepository.deleteById(id);
    }
    
    public List<Product> findByTitle(String title) {
        return productRepository.findByTitle(title);
    }
    
    public List<Product> findByOwnerId(String ownerId) {
        return productRepository.findByOwnerId(ownerId);
    }
    
    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    public List<Product> findByPriceBetween(Integer minPrice, Integer maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }
}