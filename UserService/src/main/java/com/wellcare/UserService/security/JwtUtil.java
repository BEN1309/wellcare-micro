package com.wellcare.UserService.security;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private static final String SECRET = "mysecretkeymysecretkeymysecretkey123"; // should be min 32 chars
    private static final long EXPIRATION = 1000 * 60 * 60; // 1 hour
	
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
    
    public String generateToken(String username) {
    	return Jwts.builder()
    			.setSubject(username)
    			.setIssuedAt(new Date(System.currentTimeMillis()))
    			.setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
    			.signWith(key, SignatureAlgorithm.HS256)
    			.compact();
    }
    
    public String extractUsername(String token) {
    	return Jwts.parserBuilder()
    			.setSigningKey(key)
    			.build()
    			.parseClaimsJws(token)
    			.getBody()
    			.getSubject();
    
    }
    
    public boolean validateToken(String token, String username) {
    	try {
    		String extractedUsername = extractUsername(token);
    		return extractedUsername.equals(username) && !isTokenExpired(token);
    	}catch(Exception e) {
    		return false;
    	}
    }
    
 // 🔹 Overload to work with UserDetails
    public boolean validateToken(String token, UserDetails userDetails) {
        return validateToken(token, userDetails.getUsername());
    }
    
    
    private boolean isTokenExpired(String token) {
    	Date expiration = Jwts.parserBuilder()
    	.setSigningKey(key)
    	.build()
    	.parseClaimsJws(token)
    	.getBody()
    	.getExpiration();
    	
    	return expiration.before(new Date());
    }
    
    
    
}
