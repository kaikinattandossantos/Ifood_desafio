package com.base.demo.repository;

import com.base.demo.model.category.Categories;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends MongoRepository<Categories, String> {
    List<Categories> findByTitle(String title);
    Optional<Categories> findByOwnerId(String ownerId);
}