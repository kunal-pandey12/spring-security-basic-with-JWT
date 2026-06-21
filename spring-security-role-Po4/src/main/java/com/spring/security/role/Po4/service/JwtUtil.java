package com.spring.security.role.Po4.service;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtUtil {

    private static final String SECRET_KEY_STRING ="my-super-secret-key-for-jwt-authentication-123456";
    private final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());

    public String generateToken(String username) {

        String token = Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 10))
                .signWith(SECRET_KEY)
                .compact();
        System.out.println("Generate Token" + token);
        return token;
    }

    public boolean validateToken(String token) {

        try {
            Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e) {
            System.out.println("Token Expired" + e.getMessage());
            return false;
        } catch (SignatureException e) {
            System.out.println("Invalid JWT Signature" + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("JWT exception" + e.getMessage());
            return false;
        }
    }
}
