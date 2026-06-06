package com.emranhss.TestSpringBoot.service;

import com.emranhss.TestSpringBoot.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT Service
 *
 * Responsible for:
 * 1. Generating JWT Tokens
 * 2. Extracting data from JWT
 * 3. Validating JWT
 * 4. Checking token expiration
 */
@Service
@RequiredArgsConstructor
public class JwtService {

    /**
     * Reads JWT configuration values
     * from application.properties/application.yml
     */
    private final JwtProperties jwtProperties;

    /**
     * Generate token without additional claims.
     *
     * Example:
     * generateToken(userDetails)
     */
    public String generateToken(UserDetails userDetails) {

        return generateToken(Map.of(), userDetails);
    }

    /**
     * Generate JWT token with custom claims.
     *
     * Example Claims:
     * {
     *   "role":"ADMIN",
     *   "department":"IT"
     * }
     */
    public String generateToken(
            Map<String, Object> extractClaims,
            UserDetails userDetails
    ) {

        // Copy incoming claims
        Map<String, Object> claims =
                new HashMap<>(extractClaims);

        /**
         * Extract first role from user authorities.
         *
         * Example:
         * ROLE_ADMIN
         * ROLE_USER
         */
        String role = userDetails.getAuthorities()
                .stream()
                .map(grantedAuthority ->
                        grantedAuthority.getAuthority())
                .findFirst()
                .orElse("USER");

        // Store role inside JWT
        claims.put("role", role);

        /**
         * Build JWT token
         */
        return Jwts.builder()

                // Custom claims
                .setClaims(claims)

                // User email/username
                .setSubject(userDetails.getUsername())

                // Token creation time
                .setIssuedAt(new Date())

                // Token expiry time
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + jwtProperties.getExpiration()
                        )
                )

                /**
                 * Sign token using secret key.
                 *
                 * IMPORTANT:
                 * Use HS256 with HMAC key.
                 */
                .signWith(
                        getSignKey(),
                        SignatureAlgorithm.HS256
                )

                .compact();
    }

    /**
     * Creates signing key from secret string.
     *
     * Secret must be at least 32 bytes
     * for HS256.
     */
    private Key getSignKey() {

        return Keys.hmacShaKeyFor(
                jwtProperties.getSecret()
                        .getBytes(StandardCharsets.UTF_8)
        );
    }

    /**
     * Extract username/email from JWT.
     */
    public String extractUsername(String token) {

        return extractClaim(
                token,
                Claims::getSubject
        );
    }

    /**
     * Generic method to extract any claim.
     *
     * Example:
     * extractClaim(token, Claims::getExpiration)
     */
    private <T> T extractClaim(
            String token,
            Function<Claims, T> claimsResolver
    ) {

        Claims claims =
                Jwts.parser()
                        .setSigningKey(getSignKey())
                        .build()
                        .parseClaimsJws(token)
                        .getPayload();

        return claimsResolver.apply(claims);
    }

    /**
     * Check whether token has expired.
     */
    private boolean isTokenExpired(String token) {

        return extractClaim(
                token,
                Claims::getExpiration
        ).before(new Date());
    }

    /**
     * Validate token.
     *
     * Conditions:
     * 1. Username matches.
     * 2. Token not expired.
     */
    public boolean isTokenValid(
            String token,
            UserDetails userDetails
    ) {

        String username =
                extractClaim(token, Claims::getSubject);

        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }
}