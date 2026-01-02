package com.vocalbridge.security;

import com.vocalbridge.repo.TenantRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ApiKeyInterceptor implements HandlerInterceptor {

    private final TenantRepository tenants;

    public ApiKeyInterceptor(TenantRepository tenants) {
        this.tenants = tenants;
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        // ✅ Allow preflight to pass through completely
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // Public endpoints
        if (request.getRequestURI().startsWith("/public")) {
            return true;
        }

        String apiKey = request.getHeader("X-API-Key");

        if (apiKey == null ||
                tenants.findAll().stream().noneMatch(t -> apiKey.equals(t.getApiKey()))) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        return true;
    }
}

