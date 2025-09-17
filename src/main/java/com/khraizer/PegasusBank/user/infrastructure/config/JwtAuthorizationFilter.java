package com.khraizer.PegasusBank.user.infrastructure.config;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.khraizer.PegasusBank.user.infrastructure.exception.TokenExpiredException;
import com.khraizer.PegasusBank.user.infrastructure.exception.TokenInvalidException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class JwtAuthorizationFilter extends OncePerRequestFilter {

    private final TokenService tokenService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")){
            String token = bearerToken.substring(7);
            try {
                UsernamePasswordAuthenticationToken authentication = tokenService.getAuthentication(token);
                if (authentication != null){
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }else{
                    writeErrorResponse(response, "Expired session", HttpStatus.UNAUTHORIZED);
                    return;
                }
            } catch (TokenExpiredException e) {
                writeErrorResponse(response, e.getMessage(), HttpStatus.UNAUTHORIZED);
                return;
            } catch (TokenInvalidException e) {
                writeErrorResponse(response, e.getMessage(), HttpStatus.BAD_REQUEST);
                return;
            }
        }
        filterChain.doFilter(request, response);
    }

    private void writeErrorResponse(HttpServletResponse response, String message, HttpStatus status) throws IOException {
        response.setHeader("Error", message);
        response.setStatus(status.value());
        Map<String, String> unSuccessResponse = new HashMap<>();
        unSuccessResponse.put("Tittle", message);
        unSuccessResponse.put("Status", status.toString());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        new ObjectMapper().writeValue(response.getOutputStream(), unSuccessResponse);
    }
}
