package com.SIH.Security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtUtils {
    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expirationMs}")
    private long jwtExpirationMs;

    private Algorithm algorithm() {
        return Algorithm.HMAC256(jwtSecret);
    }

    public String generateToken(String username, Set<String> roles) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + jwtExpirationMs);
        return JWT.create()
                .withSubject(username)
                .withClaim("roles", new ArrayList<>(roles))
                .withIssuedAt(now)
                .withExpiresAt(expiry)
                .sign(algorithm());
    }

    public boolean validateToken(String token) {
        try {
            JWT.require(algorithm()).build().verify(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        DecodedJWT decoded = JWT.require(algorithm()).build().verify(token);
        return decoded.getSubject();
    }

    @SuppressWarnings("unchecked")
    public Set<String> getRolesFromToken(String token) {
        DecodedJWT decoded = JWT.require(algorithm()).build().verify(token);
        List<String> roles = decoded.getClaim("roles").asList(String.class);
        return roles == null ? Collections.emptySet() : new HashSet<>(roles);
    }
}