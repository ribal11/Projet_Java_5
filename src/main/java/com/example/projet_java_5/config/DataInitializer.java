package com.example.projet_java_5.config;

import com.example.projet_java_5.Repositories.UserRepo;
import com.example.projet_java_5.entites.User;
import com.example.projet_java_5.enums.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    private final PasswordEncoder passwordEncoder;
    public DataInitializer(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
    @Bean
    CommandLineRunner initDatabase(UserRepo userRepo) {
        return args -> {

            if (userRepo.count() == 0) {
                User usr = new User("ribal", "ribal@gmail.com", Role.ADMIN);
                usr.setPassword(passwordEncoder.encode("123456"));
                usr.setEnabled(true);
                userRepo.save(usr);
            }
        };
    }
}
