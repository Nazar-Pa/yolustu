package com.yolustu.yolustu.security;

import com.yolustu.yolustu.exception.TokenExpired;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@Service
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    private static final List<String> PUBLIC_URLS = List.of(
            "/api/v1/auth/authenticate",
            "/api/v1/auth/register",
            "/api/v1/auth/refresh",
            "/api/v1/public",
            "/",
            "/home",
            "/index.html"
    );


//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain filterChain
//    ) throws ServletException, IOException {
////        if(request.getServletPath().contains("/api/v1/auth")) {
////            filterChain.doFilter(request, response);
////            return;
////        }
//
//        String path = request.getServletPath();
//
//        // 1. Allow public endpoints
//        if (isPublicEndpoint(path)) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//        final String authHeader = request.getHeader(AUTHORIZATION);
//        String jwt = null;
//        final String userEmail;
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//            jwt = authHeader.substring(7);
////            filterChain.doFilter(request, response);
////            return;
//        }
//
//        if (jwt == null) {
//            Cookie[] cookies = request.getCookies();
//            if (cookies != null) {
//                for (Cookie cookie : cookies) {
//                    if (cookie.getName().equals("sessionToken")) {
//                        jwt = cookie.getValue();
//                        break;
//                    }
//                }
//            }
//        }
//
//        if (jwt == null) {
//            Cookie cookieToDelete = new Cookie("sessionToken", null);
//            cookieToDelete.setMaxAge(0);
//            cookieToDelete.setPath("/");
//            cookieToDelete.setHttpOnly(true);
//            response.addCookie(cookieToDelete);
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.getWriter().write("NO_TOKEN");
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        try {
//            userEmail = jwtService.extractUsername(jwt);
//        } catch (ExpiredJwtException e) {
//            Cookie cookieToDelete = new Cookie("sessionToken", null);
//            cookieToDelete.setMaxAge(0);
//            cookieToDelete.setPath("/");
//            cookieToDelete.setHttpOnly(true);
//            response.addCookie(cookieToDelete);
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.getWriter().write("TOKEN_EXPIRED");
//            return;
//        }
//        // check if userEmail is not null and also not authenticated
//        if(userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//            UserDetails userDetails = userDetailsService.loadUserByUsername(userEmail);
//            if(jwtService.isTokenValid(jwt, userDetails)) {
//                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//                        userDetails,
//                        null,
//                        userDetails.getAuthorities()
//                );
//                authToken.setDetails(
//                        new WebAuthenticationDetailsSource().buildDetails(request)
//                );
//                SecurityContextHolder.getContext().setAuthentication(authToken);
//            }
//        }
//        filterChain.doFilter(request, response);
//    }

@Override
protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {

    final String authHeader = request.getHeader(AUTHORIZATION);

    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        filterChain.doFilter(request, response);
        return;
    }

    try {
        final String jwt = authHeader.substring(7);
        final String userEmail = jwtService.extractUsername(jwt);

        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(userEmail);
            if (jwtService.isTokenValid(jwt, userDetails)) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
    } catch (Exception e) {
        // If token is expired or malformed, we don't set the Authentication.
        // The EntryPoint will catch this and return the 401.
    }

    filterChain.doFilter(request, response);
}



    private boolean isPublicEndpoint(String path) {
        return PUBLIC_URLS.stream().anyMatch(path::startsWith);
    }

}
