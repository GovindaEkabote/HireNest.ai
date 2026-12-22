
package com.hirenest.ai.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Service
public class JwtUtil {

    private final SecretKey key ;

    public JwtUtil(
            @Value("${security.jwt.secret}") String secret
    ) {
        this.key = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractEmail(String token) {
        return extractAllClaims(token)
                .get("email", String.class);
    }

    public String extractAuthorities(String token) {
        return extractAllClaims(token)
                .get("Authorities", String.class);
    }

    public Long extractUserID(String token) {
        Number userId = extractAllClaims(token)
                .get("userID", Number.class);

        return userId != null ? userId.longValue() : null;
    }

    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);

            return claims.getExpiration() != null
                    && claims.getExpiration().getTime()
                    > System.currentTimeMillis();

        } catch (ExpiredJwtException e) {
            System.out.println("JWT EXPIRED: " + e.getMessage());

        } catch (SignatureException e) {
            System.out.println("JWT SIGNATURE ERROR: " + e.getMessage());

        } catch (MalformedJwtException e) {
            System.out.println("JWT MALFORMED: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("JWT ERROR: " + e.getMessage());
        }

        return false;
    }
}
