package com.kvcapp.event.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class MockAuthFilter extends OncePerRequestFilter {
    @Value("${security.mock.token}")
    private String mockToken;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String path = request.getRequestURI();

        // Public endpoints
        if (path.startsWith("/kvcapp/v1/event/auth")
                || path.startsWith("/kvcapp/v1/event/v3")
                || path.startsWith("/kvcapp/v1/event/swagger-ui")
                || path.startsWith("/kvcapp/v1/event/swagger-ui.html")
                || path.startsWith("/kvcapp/v1/event/h2-console")) {
            filterChain.doFilter(request, response);
            return;
        }

        String auth = request.getHeader("Authorization");
        if (auth == null || !auth.equals("Bearer " + mockToken)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{"error":"Unauthorized - supply Authorization: Bearer " + mockToken + ""}");
            return;
        }
        filterChain.doFilter(request, response);
    }
}
