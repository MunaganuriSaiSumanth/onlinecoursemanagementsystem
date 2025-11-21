package com.project.OnlineCourseManagementSystem.services;


import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {
	
	@Value("${application.security.jwt.secret-key}")
	private String secretKey;
	
	
	

	public String generateToken(String userName) {
		
		Map<String,Object> claim = new HashMap<>();
		
		return Jwts.builder()
				.claims(claim)
				.subject(userName)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+ 1000*60*60*3))
				.signWith(getKey(),SignatureAlgorithm.HS256)
				.compact();
	}
	

	private Key getKey() {
	    byte[] keyBytes = Decoders.BASE64.decode(secretKey);
	    return Keys.hmacShaKeyFor(keyBytes);
	    
	}
	
	
	// validation part
	
	
	public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    
    private Claims extractAllClaims(String token) {
        // 
        return Jwts.parser()
                .setSigningKey(getKey()) // Use the secret key for parsing
                .build()
                .parseClaimsJws(token) // Parses and validates the token's signature
                .getBody();
    }
    
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }


    // VITAL: Re-introducing the method that the JwtFilter MUST use to avoid runtime crashes
    public boolean isTokenValid(String token) {
        try {
            Jwts.parser()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (SecurityException | MalformedJwtException e) {
            System.err.println("❌ SECURITY ERROR (Signature Mismatch or Malformed JWT): " + e.getMessage());
        } catch (ExpiredJwtException e) {
            System.err.println("❌ EXPIRATION ERROR (Token Expired): " + e.getMessage());
        } catch (UnsupportedJwtException e) {
            System.err.println("❌ UNSUPPORTED JWT: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("❌ ILLEGAL ARGUMENT (JWT string is empty): " + e.getMessage());
        }
        return false;
    }

}