package com.proje.blog.service;

import com.proje.blog.model.Category;

import java.util.List;

public interface ICategoryService {
    Category saveCategory(Category category);
    List<Category> getAllCategories();
}
