package com.khraizer.PegasusBank.user.infrastructure.config;

import com.khraizer.PegasusBank.user.infrastructure.exception.TokenExpiredException;
import com.khraizer.PegasusBank.user.infrastructure.exception.TokenInvalidException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Date;
import java.util.List;

@Service
public class TokenService {
    private final String accessTokenSecret;
    private final Long accessTokenValidateSeconds;
    private final String microserviceName;

    public TokenService(@Value("${jwt.access.token.secret}") String accessTokenSecret,
                        @Value("${jwt.access.token.validate.seconds}") Long accessTokenValidateSeconds,
                        @Value("${spring.application.name}") String microserviceName) {
        this.accessTokenSecret = accessTokenSecret;
        this.accessTokenValidateSeconds = accessTokenValidateSeconds;
        this.microserviceName = microserviceName;
    }

    public String generateToken(String userId, Collection<? extends GrantedAuthority> authorities){
        Long expirationTime = accessTokenValidateSeconds * 1_000;
        Date expirationDate = new Date(System.currentTimeMillis() + expirationTime);
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        return Jwts.builder()
                .setSubject(userId)
                .setExpiration(expirationDate)
                .setIssuer(this.microserviceName)
                .claim("roles", roles)
                .signWith(Keys.hmacShaKeyFor(this.accessTokenSecret.getBytes()))
                .compact();
    }

    public UsernamePasswordAuthenticationToken getAuthentication(String token) throws TokenExpiredException, TokenInvalidException{
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(this.accessTokenSecret.getBytes())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            String userId = claims.getSubject();
            List<String> roles = claims.get("roles", List.class);
            return new UsernamePasswordAuthenticationToken(userId, null, roles.stream().map(SimpleGrantedAuthority::new).toList());
        } catch (JwtException e) {
            if (e.getMessage().startsWith("JWT expired")){
                throw new TokenExpiredException("Token expired.");
            }
            throw new TokenInvalidException("Token invalid.");
        }
    }
}
