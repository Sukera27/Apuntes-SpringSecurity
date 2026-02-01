package com.example.Authentication.security.filter;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.Authentication.security.service.JwtServiceImpl;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@AllArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtServiceImpl jwtService;

    private final UserDetailsService userDetailsService;

    private static final String BEARER_PREFIX ="Bearer ";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String token = getTokenFromRequest(request);
        final String username;

        if(token == null){
            filterChain.doFilter(request, response);
            return;
        }
        try {
            username = jwtService.getUsernameFromAccessToken(token);
        } catch (JwtException e) {
            // Captura errores específicos de JWT (token expirado, firma inválida, etc.)
            log.warn("Error de token JWT de Acceso (inválido/expirado) en {}: {}", request.getRequestURI(), e.getMessage());
            filterChain.doFilter(request, response);
            return;
        } catch (Exception e) {
            // Captura de otras excepciones inesperadas (ej. problemas de decodificación)
            log.error("Error inesperado durante el procesamiento del token: {}", e.getMessage());
            filterChain.doFilter(request, response);
            return;
        }


        if(username != null && SecurityContextHolder.getContext().getAuthentication()== null){
            

            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            if(jwtService.isAccessTokenValid(token, userDetails)){

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
                log.info("Usuario autenticado exitosamente: {}", username);  
            }

              
        }
        


        filterChain.doFilter(request, response);
        
    }

    private String getTokenFromRequest(HttpServletRequest request){
        final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if(StringUtils.hasText(authHeader) && authHeader.startsWith(BEARER_PREFIX)){
            return authHeader.substring(BEARER_PREFIX.length());
        }
        return null;
    }



}
