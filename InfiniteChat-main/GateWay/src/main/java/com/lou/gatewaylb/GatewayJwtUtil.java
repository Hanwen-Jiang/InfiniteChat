package com.lou.gatewaylb;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;

public class GatewayJwtUtil {

    private static final String TOKEN_SECRET_KEY = "lou";

    private GatewayJwtUtil() {
    }

    public static String parseSubject(String token) {
        if (StringUtils.isEmpty(token)) {
            return null;
        }
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(TOKEN_SECRET_KEY.getBytes(StandardCharsets.UTF_8))
                    .parseClaimsJws(token)
                    .getBody();
            return claims.getSubject();
        } catch (JwtException e) {
            return null;
        }
    }
}
