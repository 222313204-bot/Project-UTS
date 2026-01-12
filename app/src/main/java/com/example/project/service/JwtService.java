package com.example.project.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

// 1. Hapus @Service dan import Spring Security
public class JwtService {

    // 2. Masukkan Secret Key Anda secara manual (Base64 atau String panjang)
    private String secretKeyString = "MASUKKAN_SECRET_KEY_ANDA_YANG_SANGAT_PANJANG_MINIMAL_32_KARAKTER";

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secretKeyString.getBytes());
    }

    // 3. Ubah validateToken agar tidak bergantung pada UserDetails (Spring Security)
    public boolean validateToken(String token, String storedUsername) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(storedUsername) && !isTokenExpired(token));
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        // Gunakan parserBuilder untuk kompatibilitas JJWT di Android
        final Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claimsResolver.apply(claims);
    }
}