package com.groupH.chat.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {

  private static final String SECRET_KEY = "your-secure-secret-key-that-is-very-long";
  private static final long EXPIRATION_TIME = 86400000; // 1 day

  private SecretKey getSigningKey() {
    return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
  }

  public String generateToken(String email) {
    Key key = getSigningKey();

    return Jwts.builder()
        .subject(email)
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
        .signWith(key)
        .compact();
  }

  public String extractEmail(String token) {
    try {
      Claims claims = Jwts.parser()
          .verifyWith(getSigningKey())
          .build()
          .parseSignedClaims(token)
          .getPayload();

      return claims.getSubject();
    } catch (JwtException e) {
      // Handle invalid token scenarios
      throw new IllegalArgumentException("Invalid or expired token");
    }
  }

  public boolean validateToken(String token, String userEmail) {
    try {
      String extractedEmail = extractEmail(token);
      return extractedEmail.equals(userEmail);
    } catch (Exception e) {
      return false;
    }
  }
}

