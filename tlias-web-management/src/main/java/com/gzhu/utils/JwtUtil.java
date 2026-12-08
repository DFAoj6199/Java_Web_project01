package com.gzhu.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

public class JwtUtil {
    private static final SecretKey key = Jwts.SIG.HS256.key().build();
    private static final Long expire = 60 * 60 * 1000 * 12L;

    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder().claims(claims).signWith(key, Jwts.SIG.HS256).expiration(new Date(System.currentTimeMillis() + expire)).compact();
    }

    public static Claims parseToken(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }
}
