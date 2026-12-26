package com.psb.meeting_scheduler.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.
        SimpleGrantedAuthority;
import org.springframework.security.core.context.
        SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.
        OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException,
            IOException {
    	
    	if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {

    	    filterChain.doFilter(request, response);

    	    return;

    	}

        String authHeader =
                request.getHeader(
                        "Authorization");

        if(authHeader == null ||
           !authHeader.startsWith(
                   "Bearer ")) {

            filterChain.doFilter(
                    request,
                    response);

            return;
        }

        String token =
                authHeader.substring(7);

        if(jwtUtil.validate(token)) {

            String username =
                    jwtUtil.getUsername(
                            token);

            String role =
                    jwtUtil.getRole(
                            token);

            UsernamePasswordAuthenticationToken
                    authentication =
                    new UsernamePasswordAuthenticationToken(
                            username,
                            null,
                            List.of(
                                    new SimpleGrantedAuthority(
                                            "ROLE_" + role)));

            SecurityContextHolder
                    .getContext()
                    .setAuthentication(
                            authentication);
        }

        filterChain.doFilter(
                request,
                response);
    }
}
