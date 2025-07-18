package com.withhelp.coomooz.config.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException, ServletException {
        // 인증된 사용자가 권한이 없는 리소스에 접근할 때 호출됩니다.
        // 여기서는 403 Forbidden 응답을 보냅니다.
        response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
    }
}
