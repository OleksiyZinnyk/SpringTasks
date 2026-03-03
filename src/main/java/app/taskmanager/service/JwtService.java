package app.taskmanager.service;

import app.taskmanager.model.dto.JwtAuthentificationDTO;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Component
public class JwtService {

    private static final Logger log = LoggerFactory.getLogger(JwtService.class);

    @Value("D6nya2L7Tx3SLIKOLobPEnCZfMVfPe2DXwCWLWlrY3G ")
    private String jwtSecret;

    public JwtAuthentificationDTO generateAuthToken(String email) {
        log.info("Starting token generation for email: {}", email);
        JwtAuthentificationDTO jwtDto = new JwtAuthentificationDTO();
        jwtDto.setToken(generateJwtToken(email));
        jwtDto.setRefreshToken(generateRefreshToken(email));
        log.info("Successfully generated auth tokens for email: {}", email);
        return jwtDto;
    }

    public JwtAuthentificationDTO refreshBaseToken(String email, String refreshToken) {
        log.info("Refreshing base token for email: {}", email);
        JwtAuthentificationDTO jwtDto = new JwtAuthentificationDTO();
        jwtDto.setToken(generateJwtToken(email));
        jwtDto.setRefreshToken(refreshToken);
        log.info("Successfully refreshed base token for email: {}", email);
        return jwtDto;
    }

    public String getEmailFromToken(String token) {
        log.info("Extracting email from token");
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    public boolean validateJwtToken(String token) {
        log.info("Starting JWT token validation");
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSignInKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            log.info("JWT token successfully validated");
            return true;
        } catch (ExpiredJwtException expEx) {
            log.error("Expired JwtException ", expEx);
        } catch (UnsupportedJwtException expEx) {
            log.error("Unsupported JwtException ", expEx);
        } catch (MalformedJwtException expEx) {
            log.error("Malformed JwtException ", expEx);
        } catch (SecurityException expEx) {
            log.error("Security Exception ", expEx);
        } catch (Exception expEx) {
            log.error("Invalid token ", expEx);
        }
        return false;
    }

    private String generateJwtToken(String email) {
        log.info("Generating JWT token for email: {}", email);
        Date date = Date.from(LocalDateTime.now().plusHours(2).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .setSubject(email)
                .setExpiration(date)
                .signWith(getSignInKey())
                .compact();
    }

    private String generateRefreshToken(String email) {
        log.info("Generating refresh token for email: {}", email);
        Date date = Date.from(LocalDateTime.now().plusDays(1).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .setSubject(email)
                .setExpiration(date)
                .signWith(getSignInKey())
                .compact();
    }

    private SecretKey getSignInKey() {
        log.info("Generating signing key from secret");
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
