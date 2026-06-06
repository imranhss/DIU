package com.emranhss.TestSpringBoot.config;

import com.emranhss.TestSpringBoot.repository.TokenRepository;
import com.emranhss.TestSpringBoot.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * JWT Authentication Filter
 *
 * This filter executes once for every incoming HTTP request.
 * It performs the following tasks:
 *
 * 1. Reads JWT token from browser cookies.
 * 2. Extracts user email from JWT.
 * 3. Verifies token validity.
 * 4. Checks token status from database.
 * 5. Creates Spring Security Authentication object.
 * 6. Stores authentication information in SecurityContext.
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private UserDetailsService userDetailsService;

    /**
     * This method is executed for every request.
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // Variable to hold JWT token
        String jwt = null;

        /**
         * Read all cookies from the request.
         * Search for cookie named "jwt".
         */
        if (request.getCookies() != null) {

            for (Cookie cookie : request.getCookies()) {

                if ("jwt".equals(cookie.getName())) {
                    jwt = cookie.getValue();
                    break; // Stop loop once JWT is found
                }
            }
        }

        /**
         * If no JWT token exists,
         * continue request processing without authentication.
         */
        if (jwt == null) {
            filterChain.doFilter(request, response);
            return;
        }

        String userEmail;

        try {

            /**
             * Extract email/username from JWT token.
             *
             * Possible exceptions:
             * - Expired token
             * - Invalid signature
             * - Malformed token
             */
            userEmail = jwtService.extractUsername(jwt);

        } catch (Exception e) {

            /**
             * Token is invalid or expired.
             * Return HTTP 401 Unauthorized.
             */
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid JWT or expired token");
            return;
        }

        /**
         * Authenticate only if:
         * 1. Email extracted successfully.
         * 2. No authentication already exists in SecurityContext.
         */
        if (userEmail != null
                && SecurityContextHolder.getContext().getAuthentication() == null) {

            /**
             * Load user information from database
             * using email extracted from token.
             */
            UserDetails userDetails =
                    userDetailsService.loadUserByUsername(userEmail);

            /**
             * Verify token exists in database
             * and has not been revoked.
             *
             * This allows:
             * - Logout functionality
             * - Token revocation
             * - Multiple session management
             */
            boolean isTokenValidInDB =
                    tokenRepository.findAllByToken(jwt)
                            .stream()
                            .anyMatch(token ->
                                    !token.isRevoked()
                            );

            /**
             * Validate:
             * 1. JWT signature and expiration.
             * 2. Database token status.
             */
            if (!jwtService.isTokenValid(jwt, userDetails)
                    || !isTokenValidInDB) {

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid JWT or expired token");
                return;
            }

            /**
             * Create Authentication object.
             *
             * Parameters:
             * Principal   = user details
             * Credentials = null (already authenticated)
             * Authorities = user roles/permissions
             */
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null,
                            userDetails.getAuthorities()
                    );

            /**
             * Attach request-specific details.
             *
             * Example:
             * - IP Address
             * - Session ID
             */
            authToken.setDetails(
                    new WebAuthenticationDetailsSource()
                            .buildDetails(request)
            );

            /**
             * Store authenticated user
             * in Spring Security Context.
             *
             * After this, user becomes authenticated
             * for the current request.
             */
            SecurityContextHolder.getContext()
                    .setAuthentication(authToken);
        }

        /**
         * Continue processing the request.
         * Pass control to next filter in filter chain.
         */
        filterChain.doFilter(request, response);
    }
}


//Request Flow Diagram


//  Client Request
//      |
//
//        JwtAuthenticationFilter
//      |
//              +--> Read JWT Cookie
//      |
//              +--> JWT Found?
//        |
//        +--> No --> Continue Request
//             |
//                     +--> Yes
//                    |
//                            +--> Extract Email
//                    |
//                            +--> Validate JWT
//                    |
//                            +--> Check Token in DB
//                    |
//                            +--> Create Authentication
//                    |
//                            +--> Set SecurityContext
//                    |
//                            +--> Continue Request