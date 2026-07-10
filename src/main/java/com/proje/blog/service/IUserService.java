// src/main/java/com/proje/blog/service/IUserService.java
package com.proje.blog.service;

import com.proje.blog.model.User;

public interface IUserService {
    User register(User user);
    User login(String email, String password);
}