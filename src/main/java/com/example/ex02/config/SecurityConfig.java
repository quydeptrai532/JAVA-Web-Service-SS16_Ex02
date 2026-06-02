package com.example.ex01.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Mã hóa mật khẩu bằng BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Bước 3: Khởi tạo 2 tài khoản tĩnh trong bộ nhớ (In-Memory)
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails alice = User.builder()
                .username("alice")
                .password(passwordEncoder.encode("password123"))
                .roles("USER")
                .build();

        UserDetails bob = User.builder()
                .username("bob")
                .password(passwordEncoder.encode("password456"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(alice, bob);
    }

    // Bước 4: Cấu hình SecurityFilterChain phân quyền API theo Lambda DSL
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Tắt CSRF bảo vệ cho REST API
                .csrf(csrf -> csrf.disable())

                // Cấu hình phân luồng request
                .authorizeHttpRequests(auth -> auth
                        // Cho phép truy cập tự do vào các API thuộc nhóm auth
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        // Tất cả các request khác bắt buộc phải đăng nhập
                        .anyRequest().authenticated()
                )

                // Bật phương thức xác thực HTTP Basic Auth
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}