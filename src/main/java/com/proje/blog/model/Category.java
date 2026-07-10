package com.proje.blog.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
@Entity
@Table(name = "categories")
@Data
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    // Bir kategori birçok yazıya sahip olabilir (Opsiyonel: Çift yönlü ilişki için)
    @OneToMany(mappedBy = "category")
    @JsonIgnore
    private List<Post> posts;
}
