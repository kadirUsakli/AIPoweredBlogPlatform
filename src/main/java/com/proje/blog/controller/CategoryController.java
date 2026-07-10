package com.proje.blog.controller;

import com.proje.blog.model.Category;
import com.proje.blog.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rest/api/categories")
public class CategoryController {
    @Autowired
    private ICategoryService categoryService;
    @GetMapping(path ="/list")
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }
    @PostMapping(path ="/create")
    public Category createCategory(@RequestBody Category category) {
        return categoryService.saveCategory(category);
    }
}
