package com.example.ecomuserservice.Config;

import com.example.ecomuserservice.Service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private Log logger = LogFactory.getLog(JwtAuthFilter.class);

    String secretKeyEnv = System.getenv("SECRET_KEY");
    SecretKey secretKey = Keys.hmacShaKeyFor(secretKeyEnv.getBytes(StandardCharsets.UTF_8));


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        logger.info("-----------------------------------------------------------");

        logger.info("SECRET_KEY : " + secretKeyEnv);

        logger.info("-----------------------------------------------------------");

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        logger.info("Auth header is " + authHeader);
        logger.info("-----------------------------------------------------------");

        String token = authHeader.substring(7);
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();


            String usertype = claims.get("UserType", String.class);
            if (usertype == null) {
                usertype = claims.get("usertype", String.class); // fallback if lowercase
            }

            logger.info("usertype is " + usertype);
            logger.info("-----------------------------------------------------------");

            String uri = request.getRequestURI();
            if (uri.startsWith("/user") && (usertype == null || !"ADMIN".equalsIgnoreCase(usertype))) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                return;
            }

            // store usertype in request for later usage if needed
            request.setAttribute("usertype", usertype);


            /* (VERY IMPORTANT LINE) */
            // inside doFilterInternal, after you validated token and checked role:
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(claims.getSubject(), null, List.of());
            SecurityContextHolder.getContext().setAuthentication(authentication);


            filterChain.doFilter(request, response);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            logger.error(e.getMessage());
            logger.info("-----------------------------------------------------------");
        }
    }
}
