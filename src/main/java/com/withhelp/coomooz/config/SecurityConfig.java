package com.withhelp.coomooz.config;

import com.withhelp.coomooz.config.security.CustomAccessDeniedHandler;
import com.withhelp.coomooz.config.security.CustomAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import com.withhelp.coomooz.config.security.JwtAuthenticationFilter;
import com.withhelp.coomooz.config.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtTokenProvider jwtTokenProvider;
    private final CustomAccessDeniedHandler customAccessDeniedHandler;
    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/**") // 모든 요청을 이 필터 체인에서 처리하도록 명시
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // 세션 사용 안함
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/", "/index.html", "/static/**", "/logo*.png", "/favicon.ico", "/manifest.json", "/robots.txt", "/api/announces/latest", "/api/notices", "/api/qnas", "/api/press-releases").permitAll() // 프론트엔드 정적 리소스 및 공지사항 관련 API 허용
//                .requestMatchers(HttpMethod.GET, "/api/**").permitAll() // 모든 GET API 요청 허용 (포괄적인 규칙 유지)
                .requestMatchers("/api/v1/admin/sign-up", "/api/v1/admin/sign-in", "/api/v1/admin/reset-password").permitAll() // 관리자 회원가입, 로그인 및 비밀번호 재설정 허용
                .requestMatchers("/admin/**").hasRole("ADMIN") // /admin 경로에 대한 접근 제어 (ADMIN 권한 필요)
                .requestMatchers("/admin/login").permitAll() // /admin/login 페이지는 인증 없이 접근 허용
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/webjars/**", "/access-denied").permitAll() // Swagger 및 기타 정적 리소스 허용하
                .anyRequest().authenticated() // 그 외 모든 요청은 인증된 사용자만 접근 가능
            )
            .exceptionHandling(exceptions -> exceptions
                .authenticationEntryPoint(customAuthenticationEntryPoint)
                .accessDeniedHandler(customAccessDeniedHandler)
            )
            .addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider), UsernamePasswordAuthenticationFilter.class); // JWT 필터 추가

        return http.build();
    }
}
