package org.anmol.jwtdemo.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;


@Component
public class JwtUtil {
    private final String SECRET_KEY="mysecretkeymysecretkeymysecretkey123456";
    public String generateToken(String email,String role){
        return Jwts.builder().subject(email).claim("role",role).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+1000*60*6))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes())).compact();
    }
    public Claims extractClaims(String token){
        return Jwts.parser().verifyWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes())).build().parseSignedClaims(token).getPayload();
    }
    public String extractUsername(String token){
        return extractClaims(token).getSubject();
    }
    public boolean validateToken(String token){
        return extractClaims(token).getExpiration().after(new Date());
    }


    Key key =
            Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public String generateRefreshToken(String email,String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role",role)
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

}
