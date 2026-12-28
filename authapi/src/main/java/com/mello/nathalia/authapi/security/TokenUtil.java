package com.mello.nathalia.authapi.security;

import com.mello.nathalia.authapi.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Collections;
import java.util.Date;

public class TokenUtil {

    public static final String EMITER = "NathaliaMello";
    public static final long EXPIRATION = 1000L * 60 * 60;
    public static final String SECRET = "0123456789012345678901234567890123456789";

    public static MyToken encode(User user) {
        try {
            Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
            String jwtToken = Jwts.builder()
                    .subject(user.getUsername())
                    .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                    .issuer(EMITER)
                    .claim("id", user.getId())
                    .signWith(key)
                    .compact();

            return new MyToken(jwtToken);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Authentication decode(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.replace("Bearer ", "");
            try {

                SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
                JwtParser parser = Jwts.parser().verifyWith(key).build();

                Jws<Claims> claims = parser.parseSignedClaims(token);

                String subject = claims.getPayload().get("sub", String.class);
                String issuer = claims.getPayload().get("iss", String.class);
                Date expiration = claims.getPayload().get("exp", Date.class);

                if (issuer.equals(EMITER)
                        && !subject.isEmpty()
                        && expiration.after(new Date(System.currentTimeMillis()))) {
                    return new UsernamePasswordAuthenticationToken("valido", null, Collections.emptyList());
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return null;
    }
}
