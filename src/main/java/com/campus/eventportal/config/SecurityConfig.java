package com.campus.eventportal.config;

import com.campus.eventportal.model.Role;
import com.campus.eventportal.model.User;
import com.campus.eventportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    private static final String ADMIN_EMAIL = "admin@campus.local";

    @Bean SecurityFilterChain chain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(a -> a
                        .requestMatchers("/signup", "/login", "/css/**", "/error").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .formLogin(f -> f.loginPage("/login").defaultSuccessUrl("/events", true).permitAll())
                .logout(l -> l.logoutSuccessUrl("/login?logout"));
        return http.build();
    }

    @Bean PasswordEncoder encoder() { return new BCryptPasswordEncoder(); }

    @Bean UserDetailsService users(UserRepository repo) {
        return email -> repo.findByEmail(email.trim().toLowerCase())
                .map(u -> org.springframework.security.core.userdetails.User
                        .withUsername(u.getEmail())
                        .password(u.getPassword())
                        .roles(u.getEmail().equals(ADMIN_EMAIL) ? "ADMIN" : u.getRole().name())
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("No such user"));
    }

    @Bean CommandLineRunner seedAdmin(UserRepository repo, PasswordEncoder enc,
                                      @Value("${app.admin.password:Admin@123}") String password) {
        return args -> {
            if (!password.isBlank() && !repo.existsByEmail(ADMIN_EMAIL))
                repo.save(new User("Admin", ADMIN_EMAIL, "ADMIN", enc.encode(password), Role.ADMIN));
        };
    }
}