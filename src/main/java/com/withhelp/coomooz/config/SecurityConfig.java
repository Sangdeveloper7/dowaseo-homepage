package com.withhelp.coomooz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {// SpringSecurity 설정,
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for API calls (consider enabling for form submissions), CSRF(Cross-Site Request Forgery) 보호를 비활성
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/webjars/**").permitAll() // Swagger UI 관련 경로 허용
                .requestMatchers("/**").permitAll() //  모든 요청에 대해 인증 없이 접근을 허용
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
