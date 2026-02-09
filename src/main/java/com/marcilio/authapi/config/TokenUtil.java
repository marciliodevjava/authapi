package com.marcilio.authapi.config;

import com.marcilio.authapi.config.token.MyToken;
import com.marcilio.authapi.model.UserModel;
import io.jsonwebtoken.Claims;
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

    private static final String AUTHORIZATION = "Authorization";
    public static final String EMISSOR = "authapi";
    public static final long EXPIRAION = 60 * 60 * 1000;
    public static final String SECRET_KEY = "7b9e6c4f-2f3a-4b1f-9d8a-8f3c2e5a6d91";

    public static MyToken encoder(UserModel userModel) {
        try {
            Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
            String expiration = String.valueOf(new Date(System.currentTimeMillis() + EXPIRAION));
            String jwtToken = Jwts.builder()
                    .subject(userModel.getName())
                    .expiration(new Date(System.currentTimeMillis() + EXPIRAION))
                    .issuer(EMISSOR)
                    .signWith(key)
                    .compact();
            return new MyToken(jwtToken, userModel, expiration);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public static Authentication decoder(HttpServletRequest request) {
        String header = request.getHeader(AUTHORIZATION);

        try {
            if (header != null && header.startsWith("Bearer ")) {
                String token = header.replace("Bearer ", "");
                SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
                JwtParser parser = Jwts.parser().verifyWith(key).build();
                Claims claims = (Claims) parser.parse(token).getPayload();

                String subject = claims.getSubject();
                String issuer = claims.getIssuer();
                Date exp = claims.getExpiration();

                if (issuer.equals(EMISSOR) && subject.length() >= 0 && exp.after(new Date(System.currentTimeMillis()))) {
                    return new UsernamePasswordAuthenticationToken("valido", token, Collections.emptyList());
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
