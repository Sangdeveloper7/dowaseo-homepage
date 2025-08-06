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
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;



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

    // 시큐리티 땜에 추가하는ㄴ 부분 CORS CORS 서     시큐리티 땜에 추가하는ㄴ 부분 CORS 서     시큐리티 땜에 추가하는ㄴ 부분 CORS 설설정 
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
    	CorsConfiguration configuration = new CorsConfiguration();
    	configuration.setAllowedOrigins(List.of("https://dowaseo.com", "https://www.dowaseo.com"));
    	configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
    	configuration.setAllowedHeaders(List.of("*"));
    	configuration.setAllowCredentials(true);

    	UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    	source.registerCorsConfiguration("/**", configuration);
    	return source;
    }



    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/**") // 모든 요청을 이 필터 체인에서 처리하도록 명시
            .csrf(csrf -> csrf.disable())
	    .cors(cors -> cors.configurationSource(corsConfigurationSource())) // ✅ CORS 설정 적용
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // 세션 사용 안함
            .authorizeHttpRequests(authorize -> authorize
                // 프론트엔드 정적 리소스 및 공지사항 관련 API 허용
                .requestMatchers("/", "/index.html", "/static/**", "/logo*.png", "/favicon.ico", "/manifest.json", "/robots.txt", "/access-denied").permitAll()

                // User Controller (Admin related) - 모두 권한 필요 없음
		.requestMatchers("/api/v1/admin/sign-in").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/v1/admin/sign-up", "/api/v1/admin/sign-in", "/api/v1/admin/reset-password").permitAll()

                // Main Controller
                .requestMatchers(HttpMethod.GET, "/api/main/latest").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/main/latest").permitAll()
		.requestMatchers("/api/main/**").hasRole("ADMIN")
                 	

                // Announce Controller
                .requestMatchers(HttpMethod.GET, "/api/announces/latest").permitAll()
                .requestMatchers("/api/announces/**").hasRole("ADMIN")

                // Business Introduce Controller
                .requestMatchers(HttpMethod.GET, "/api/business-introduces/latest").permitAll()
                .requestMatchers("/api/business-introduces/**").hasRole("ADMIN")

                // Introduce Controller
                .requestMatchers(HttpMethod.GET, "/api/introduces/latest").permitAll()
                .requestMatchers("/api/introduces/**").hasRole("ADMIN")

                // Kakao Review Controller
                .requestMatchers(HttpMethod.GET, "/api/kakao-reviews").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/kakao-reviews/admin/all").permitAll()
                .requestMatchers("/api/kakao-reviews/**").hasRole("ADMIN")

                // Notice Controller
                .requestMatchers(HttpMethod.GET, "/api/notices").permitAll()
                .requestMatchers("/api/notices/**").hasRole("ADMIN")

                // Press Release Controller
                .requestMatchers(HttpMethod.GET, "/api/press-releases").permitAll()
                .requestMatchers(HttpMethod.PUT, "/api/press-releases/{id}/view-count").permitAll()
                .requestMatchers("/api/press-releases/**").hasRole("ADMIN")

                // QnA Controller
                .requestMatchers(HttpMethod.GET, "/api/qnas").permitAll()
                .requestMatchers("/api/qnas/**").hasRole("ADMIN")

                // Review Controller
                .requestMatchers(HttpMethod.GET, "/api/reviews/latest").permitAll()
                .requestMatchers("/api/reviews/**").hasRole("ADMIN")

                // School Review Controller
                .requestMatchers(HttpMethod.GET, "/api/school-reviews").permitAll()
                .requestMatchers("/api/school-reviews/**").hasRole("ADMIN")

                // Background Image Controller
                .requestMatchers(HttpMethod.GET, "/api/background-images/active").permitAll()
                .requestMatchers("/api/background-images/**").hasRole("ADMIN")

                // Admin UI 경로
                .requestMatchers("/admin/login").permitAll()
		.requestMatchers("/admin/**").hasRole("ADMIN")

                // Swagger 및 기타 정적 리소스 허용
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/webjars/**").permitAll()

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
