package com.base.demo.controller;

import com.base.demo.model.category.Categories;
import com.base.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    @GetMapping
    public List<Categories> getAllCategories() {
        return categoryService.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Categories> getCategoryById(@PathVariable String id) {
        Optional<Categories> category = categoryService.findById(id);
        return category.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public Categories createCategory(@RequestBody Categories category) {
        return categoryService.save(category);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Categories> updateCategory(@PathVariable String id, @RequestBody Categories categoryDetails) {
        Optional<Categories> category = categoryService.findById(id);
        if (category.isPresent()) {
            Categories existingCategory = category.get();
            existingCategory.setTitle(categoryDetails.getTitle());
            existingCategory.setDescription(categoryDetails.getDescription());
            existingCategory.setOwnerId(categoryDetails.getOwnerId());
            return ResponseEntity.ok(categoryService.save(existingCategory));
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable String id) {
        if (categoryService.findById(id).isPresent()) {
            categoryService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/title/{title}")
    public List<Categories> getCategoriesByTitle(@PathVariable String title) {
        return categoryService.findByTitle(title);
    }
    
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<Categories> getCategoryByOwnerId(@PathVariable String ownerId) {
        Optional<Categories> category = categoryService.findByOwnerId(ownerId);
        return category.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
}