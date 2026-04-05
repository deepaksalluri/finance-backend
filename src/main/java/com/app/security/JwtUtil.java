package com.app.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

public class JwtUtil {

 private static final String SECRET = "mysecretkeymysecretkeymysecretkey";
 private static final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());


 public static String generateToken(String username, String role){
  return Jwts.builder()
          .setSubject(username)
          .claim("role", role)
          .setIssuedAt(new Date())
          .setExpiration(new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000))
          .signWith(key)
          .compact();
 }


 public static String extractRole(String token){
  return extractAllClaims(token).get("role", String.class);
 }


 private static Claims extractAllClaims(String token){
  return Jwts.parserBuilder()
          .setSigningKey(key)
          .build()
          .parseClaimsJws(token)
          .getBody();
 }
}