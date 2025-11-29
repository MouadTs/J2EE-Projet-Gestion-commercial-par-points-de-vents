package com.mouad.Gcomm.Security;

import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.*;

@Component
public class JwtUtil {

    private final String SECRET = "SECRET_KEY123";   //{changeable}
    private final long EXPIRATION = 1000 * 60 * 60 * 10; // 10 hours

    public String generateToken(String username) {
        return Jwts.builder()
        		.setSubject(username)
        		.setIssuedAt(new Date())
        		.setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
        		.signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
        		
    }
    public String extractUsername(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    public boolean validateToken(String token, UserDetails userDetails) {
        return extractUsername(token).equals(userDetails.getUsername());
    }
    

   
}
