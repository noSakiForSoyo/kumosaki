package com.nosakiforsoyo.server.model.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Jwts;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
public class JwtUtil {
    private String secret = "no_saki_for_soyo_279289_kumo_saki_forever_world_ave_mujica";

    private Long expiration = 360000000L;
    SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
    public String generateToken(Authentication authentication) {

        return Jwts.builder()
                .subject(authentication.getName())
                .claim("authorities", authentication.getAuthorities().stream()
                        .map(Objects::toString)
                        .toList())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }
    public String extractUsername(String token) {
        return parseToken(token).getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String username = extractUsername(token);
            return username.equals(userDetails.getUsername()) && !isExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    private Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    private boolean isExpired(String token) {
        return parseToken(token).getExpiration().before(new Date());
    }
}
