package com.proje.blog;

import com.proje.blog.model.User;
import com.proje.blog.repository.UserRepository;
import com.proje.blog.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    public void testRegister_WithValidUser_ShouldReturnSavedUser() {
        // Hazırlık
        User user = new User();
        user.setEmail("test@firat.edu.tr");
        user.setPassword("12345678"); // 8 karakter

        Mockito.when(userRepository.findByEmail(user.getEmail())).thenReturn(null);
        Mockito.when(userRepository.save(user)).thenReturn(user);

        // Aksiyon
        User savedUser = userService.register(user);

        // Kontrol
        Assertions.assertNotNull(savedUser);
        Assertions.assertEquals("test@firat.edu.tr", savedUser.getEmail());
    }

    @Test
    public void testRegister_WithShortPassword_ShouldThrowException() {
        // Hazırlık
        User user = new User();
        user.setEmail("test@firat.edu.tr");
        user.setPassword("12345"); // 8 karakterden kısa

        // Aksiyon ve Kontrol
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class, () -> {
            userService.register(user);
        });

        Assertions.assertEquals("Şifre en az 8 karakter olmalıdır!", exception.getMessage());
    }
}