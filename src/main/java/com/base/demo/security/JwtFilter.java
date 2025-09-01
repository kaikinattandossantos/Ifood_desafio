package com.base.demo.security;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JWTUtil jwtUtil = new JWTUtil(); // nossa classe de token

    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1) Pega o header Authorization
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            // 2) Remove o prefixo "Bearer "
            String token = authHeader.substring(7);
            
            // 3) Valida o token
            String subject = jwtUtil.validateToken(token);

            if (subject == null) {
                // Token inválido → bloqueia
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
        } else {
            // Sem token → bloqueia
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // 4) Se chegou até aqui → token válido, continua a requisição
        filterChain.doFilter(request, response);
    }
}
