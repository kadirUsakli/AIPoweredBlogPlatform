// src/main/java/com/proje/blog/repository/UserRepository.java
package com.proje.blog.repository;

import com.proje.blog.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email); // E-postaya göre kullanıcı getiren özel metot
}