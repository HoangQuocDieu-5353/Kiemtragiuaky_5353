package com.example.Kiemtragiuaky_5353.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Vô hiệu hóa CSRF để các form POST (đăng ký, logout) chạy không bị lỗi 403
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        // Câu 4: Phân quyền ADMIN cho khu vực quản lý
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // Câu 6 & 7: STUDENT hoặc người dùng Google (USER) được đăng ký môn học
                        .requestMatchers("/enroll/**", "/my-courses").hasAnyRole("STUDENT", "USER")

                        // Cho phép truy cập công khai: Home, Login, Register, và các tài nguyên tĩnh
                        // QUAN TRỌNG: Phải permitAll cho /images/** để WebConfig hiển thị được ảnh
                        .requestMatchers("/home", "/register", "/login", "/403", "/css/**", "/js/**", "/images/**", "/oauth2/**").permitAll()

                        // Mọi yêu cầu khác đều phải đăng nhập
                        .anyRequest().authenticated()
                )

                // Câu 5: Cấu hình Đăng nhập bằng Form truyền thống
                .formLogin(login -> login
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .failureUrl("/login?error") // Nếu sai quay lại trang login kèm thông báo lỗi
                        .permitAll()
                )

                // Câu 9: Cấu hình Đăng nhập bằng Google (OAuth2)
                .oauth2Login(oauth2 -> oauth2
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                )

                // Xử lý lỗi 403 (Truy cập bị từ chối) - Bạn đã làm trang access-denied.html
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/403")
                )

                // Cấu hình Đăng xuất
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true) // Hủy session
                        .deleteCookies("JSESSIONID") // Xóa cookie đăng nhập
                        .permitAll()
                );

        return http.build();
    }
}