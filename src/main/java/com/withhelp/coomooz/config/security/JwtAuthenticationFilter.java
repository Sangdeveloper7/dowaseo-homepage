package com.withhelp.coomooz.config.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends GenericFilterBean {

    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String requestURI = httpRequest.getRequestURI();

        // permitAll() 경로 목록 (SecurityConfig와 일치해야 함)
        // 정적 리소스 및 특정 API 엔드포인트는 토큰 검사를 건너뜁니다.
        // 중요: 이전에 `requestURI.startsWith("/")` 조건이 여기에 있었습니다.
        // 이 조건은 필터가 모든 요청에 대해 JWT 토큰 유효성 검사를 건너뛰게 하여,
        // 권한 없는 접근 문제와 잘못된 보안 컨텍스트 처리로 이어졌습니다.
        // 이제 특정 permitAll 경로만 필터를 우회하도록 수정되었습니다.
        if (requestURI.startsWith("/index.html") ||
            requestURI.startsWith("/static/") ||
            requestURI.startsWith("/logo") ||
            requestURI.startsWith("/favicon.ico") ||
            requestURI.startsWith("/manifest.json") ||
            requestURI.startsWith("/robots.txt") ||
            requestURI.equals("/api/announcement/latest") ||
            requestURI.equals("/api/main/latest") ||
            requestURI.equals("/api/introduces/latest") ||
            requestURI.equals("/api/business-introduces/latest") ||
            requestURI.equals("/api/reviews/latest") ||
            requestURI.equals("/api/qnas/latest") ||
            requestURI.equals("/api/press-releases/latest") ||
            requestURI.equals("/api/school-reviews/latest") ||
            requestURI.equals("/api/kakao-reviews/latest") ||
            requestURI.equals("/api/v1/admin/sign-up") ||
            requestURI.equals("/api/v1/admin/sign-in") ||
            requestURI.equals("/api/v1/admin/reset-password") ||
            requestURI.startsWith("/v3/api-docs") ||
            requestURI.startsWith("/swagger-ui") ||
            requestURI.startsWith("/webjars") ||
            requestURI.equals("/access-denied")) {
            chain.doFilter(request, response);
            return;
        }

        // Request Header에서 JWT 토큰 추출
        String token = jwtTokenProvider.resolveToken(httpRequest);

        // 토큰 유효성 검사
        if (token != null && jwtTokenProvider.validateToken(token)) {
            // 토큰이 유효하면 인증 정보 가져와 SecurityContext에 저장
            Authentication authentication = jwtTokenProvider.getAuthentication(token);
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        chain.doFilter(request, response);
    }
}
