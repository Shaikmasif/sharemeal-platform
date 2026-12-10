package com.sharemeal.registration_service;

import com.sharemeal.registration_service.entity.User;
import com.sharemeal.registration_service.enums.Role;
import com.sharemeal.registration_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminDataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        String adminEmail = "admin@sharemeal.com";
        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = new User();
            admin.setEmail(adminEmail);
            admin.setPasswordHash(passwordEncoder.encode("Admin@123")); // adjust setter if needed
            admin.setRole(Role.ROLE_ADMIN); // adjust enum name if needed
            userRepository.save(admin);
        }
    }
}