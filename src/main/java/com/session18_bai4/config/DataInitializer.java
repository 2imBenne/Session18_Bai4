package com.session18_bai4.config;

import com.session18_bai4.model.User;
import com.session18_bai4.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            userRepository.save(new User("admin", passwordEncoder.encode("admin123"), "ADMIN"));
            userRepository.save(new User("staff", passwordEncoder.encode("staff123"), "STAFF"));
            userRepository.save(new User("customer", passwordEncoder.encode("customer123"), "CUSTOMER"));
        };
    }
}
