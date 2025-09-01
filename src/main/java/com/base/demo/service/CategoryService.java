package com.base.demo.service;

import com.base.demo.model.category.Categories;
import com.base.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    public List<Categories> findAll() {
        return categoryRepository.findAll();
    }
    
    public Optional<Categories> findById(String id) {
        return categoryRepository.findById(id);
    }
    
    public Categories save(Categories category) {
        return categoryRepository.save(category);
    }
    
    public void deleteById(String id) {
        categoryRepository.deleteById(id);
    }
    
    public List<Categories> findByTitle(String title) {
        return categoryRepository.findByTitle(title);
    }
    
    public Optional<Categories> findByOwnerId(String ownerId) {
        return categoryRepository.findByOwnerId(ownerId);
    }
}