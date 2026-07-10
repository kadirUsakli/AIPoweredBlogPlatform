// src/main/java/com/proje/blog/repository/CategoryRepository.java
package com.proje.blog.repository;

import com.proje.blog.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}