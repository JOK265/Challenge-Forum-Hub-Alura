package com.alura.forum.security;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;


@Component
public class JwtUtil {
    private final Key key;
    private final long expiration;
    public JwtUtil(@Value("${security.jwt.secret}") String secret, @Value("${security.jwt.expiration}") long expiration) {

        byte[] bytes = secret.getBytes();

        if(bytes.length < 32){
            byte[] p = new byte[32];
            System.arraycopy(bytes,0,p,0,bytes.length); bytes = p;
        }
        this.key = Keys.hmacShaKeyFor(bytes);
        this.expiration = expiration;
    }
    public String generateToken(String username){
        Date now = new Date();
        Date exp = new Date(now.getTime()+expiration);
        return Jwts.builder().setSubject(username).setIssuedAt(now).setExpiration(exp).signWith(key, SignatureAlgorithm.HS256).compact();
    }
    public String getUsername(String token){
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
    }
}
