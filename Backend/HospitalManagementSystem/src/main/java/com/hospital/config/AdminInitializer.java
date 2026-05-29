package com.hospital.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hospital.enums.Role;
import com.hospital.model.User;
import com.hospital.repository.UserRepository;

@Configuration
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInitializer(UserRepository userRepository,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        String adminEmail = "admin@hospital.com";

        if (!userRepository.existsByEmail(adminEmail)) {

            User admin = new User();
            admin.setEmail(adminEmail);                    // ✅ email
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);

            System.out.println("✅ ADMIN user created");
            
            System.out.println(new BCryptPasswordEncoder().encode("1234"));

        }
    }
}
