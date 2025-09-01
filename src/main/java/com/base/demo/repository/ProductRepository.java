package com.base.demo.repository;

import com.base.demo.model.product.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByTitle(String title);
    List<Product> findByOwnerId(String ownerId);
    List<Product> findByCategory(String category);
    List<Product> findByPriceBetween(Integer minPrice, Integer maxPrice);
}