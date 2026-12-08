package com.gzhu;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Encoders;
import org.junit.jupiter.api.Test;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


public class JwtTest {

    @Test
    public void jwtGenTest() throws Exception{
        Map<String, Object> body = new HashMap<>();
        body.put("id", 1);
        body.put("name", "DFAoj");

        // 生成随机的Key
        SecretKey key = Jwts.SIG.HS256.key().build();
        System.out.println(Encoders.BASE64.encode(key.getEncoded()));

        // 生成jwt
        String jwt = Jwts.builder().claims(body).signWith(key).expiration(new Date(System.currentTimeMillis() + 5*1000)).compact();
        System.out.println(jwt);

        // 解析（校验）
        Claims c = Jwts.parser().verifyWith(key).build().parseSignedClaims(jwt).getPayload();
        System.out.println(c.get("id"));
        System.out.println(c.get("name"));

        System.out.println("===================PAUSE====================");
        Thread.sleep(5000);

        Claims c2 = Jwts.parser().verifyWith(key).build().parseSignedClaims(jwt).getPayload();
        System.out.println(c2.getSubject());
    }

}
