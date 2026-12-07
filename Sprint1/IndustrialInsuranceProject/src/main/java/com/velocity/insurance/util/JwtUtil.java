package com.velocity.insurance.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

/**
 * Creates JWT (JSON Web Token) strings. A JWT is a signed string that contains
 * the user id, the role and an expiry time. The server signs it with a secret
 * key, so nobody can change the content without the server noticing.
 */
@Component
public class JwtUtil {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.expiration-ms}")
	private long expirationMs;

	private SecretKey key;

	@PostConstruct
	public void init() {
		key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}

	public long getExpirationMs() {
		return expirationMs;
	}

	public String generateToken(Long userId, String role, Date issuedAt, Date expiry) {
		return Jwts.builder()
				// unique id: guarantees two logins in the same second still give two different tokens
				.id(UUID.randomUUID().toString())
				.subject(String.valueOf(userId))
				.claim("role", role)
				.issuedAt(issuedAt)
				.expiration(expiry)
				.signWith(key)
				.compact();
	}

}
