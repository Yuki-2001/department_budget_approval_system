package com.budgetapproval

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import java.util.Date

class AuthService {

    private static final String SECRET_KEY = "ThisIsAVeryStrongSecretKey1234567890!"
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 // 1 hour

    String generateToken(MasterUser user) {
        return Jwts.builder()
            .setSubject(user.email)
            .claim("role", user.role)
            .claim("userId", user.id) 
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
            .signWith(SignatureAlgorithm.HS256, SECRET_KEY.bytes)
            .compact()
    }

    Map validateToken(String token) {
        try {
            def claims = Jwts.parser()
                .setSigningKey(SECRET_KEY.bytes)
                .parseClaimsJws(token)
                .getBody()

            // Return user info from token claims
            return [
                userId: claims.get("userId"),
                role    : claims.get("role")
            ]
        } catch (Exception e) {
            return null
        }
    }

    String getEmailFromToken(String token) {
        return Jwts.parser()
            .setSigningKey(SECRET_KEY.bytes)
            .parseClaimsJws(token)
            .getBody()
            .getSubject()
    }
}
