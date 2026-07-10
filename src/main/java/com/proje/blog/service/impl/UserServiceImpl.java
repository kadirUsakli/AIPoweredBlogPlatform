package com.proje.blog.service.impl;

import com.proje.blog.model.User;
import com.proje.blog.repository.UserRepository;
import com.proje.blog.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User register(User user) {
        // E-posta zaten kayıtlı mı kontrol et
        User existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser != null) {
            throw new RuntimeException("Bu e-posta adresi zaten kullanılmaktadır!");
        }

        // Şifre uzunluğu kontrolü
        if (user.getPassword() == null || user.getPassword().length() < 8) {
            throw new RuntimeException("Şifre en az 8 karakter olmalıdır!");
        }

        return userRepository.save(user);
    }

    @Override
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("Kullanıcı bulunamadı!");
        }
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Şifre hatalı!");
        }
        return user;
    }
}
