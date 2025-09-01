package com.base.demo.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.base.demo.model.user.Admin;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hora

    public String generateToken(Admin admin) {
        return Jwts.builder()
            .setSubject(admin.getName())              // sub: nome do usuário
            .claim("role", admin.getRole())           // claim extra
            .setIssuedAt(new Date())                  // iat
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // exp
            .signWith(key, SignatureAlgorithm.HS256)  // assinatura
            .compact();
    }

    public String validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key)                   // chave usada para assinar
                    .build()
                    .parseClaimsJws(token)                // valida assinatura e expiração
                    .getBody()                            // pega o payload
                    .getSubject();                        // retorna o "sub" (id ou nome)
        } catch (Exception e) {
            // token inválido ou expirado
            return null;
        }
    }

}
