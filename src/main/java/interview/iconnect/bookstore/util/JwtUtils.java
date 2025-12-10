package interview.iconnect.bookstore.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expirationMs}")
    private long jwtExpirationMs;

    private Key getSigningKey() {
        if (jwtSecret == null || jwtSecret.trim().length() < 32) {
            throw new IllegalArgumentException(
                    "JWT secret must be at least 32 characters for HS256"
            );
        }

        return Keys.hmacShaKeyFor(jwtSecret.trim().getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // public boolean validateToken(String token) {
    //     if (token == null || token.isBlank()) return false;

    //     try {
    //         Jwts.parserBuilder()
    //                 .setSigningKey(getSigningKey())
    //                 .build()
    //                 .parseClaimsJws(token);
    //         return true;

    //     } catch (ExpiredJwtException e) {
    //         System.out.println("JWT expired: " + e.getMessage());
    //     } catch (UnsupportedJwtException e) {
    //         System.out.println("JWT unsupported: " + e.getMessage());
    //     } catch (MalformedJwtException e) {
    //         System.out.println("JWT malformed: " + e.getMessage());
    //     } catch (SignatureException e) {
    //         System.out.println("JWT signature invalid: " + e.getMessage());
    //     } catch (IllegalArgumentException e) {
    //         System.out.println("JWT illegal argument: " + e.getMessage());
    //     }

    //     return false;
    // }

    public boolean validateToken(String token) {
        if (token == null || token.isBlank()) return false;

        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;

        } catch (ExpiredJwtException e) {
            System.out.println("JWT expired: " + e.getMessage());
        } catch (UnsupportedJwtException e) {
            System.out.println("JWT unsupported: " + e.getMessage());
        } catch (MalformedJwtException e) {
            System.out.println("JWT malformed: " + e.getMessage());
        } catch (io.jsonwebtoken.security.SecurityException e) { 
            System.out.println("JWT signature invalid: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("JWT illegal argument: " + e.getMessage());
        }

        return false;
    }

    public String getEmailFromToken(String token) {
        return getAllClaims(token).getSubject();
    }

    public String getRoleFromToken(String token) {
        return getAllClaims(token).get("role", String.class);
    }

    private Claims getAllClaims(String token) {
        if (token == null || token.isBlank()) {
            throw new RuntimeException("Token is empty");
        }

        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
