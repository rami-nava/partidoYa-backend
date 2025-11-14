package com.partidoya.api.security.service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.partidoya.api.dto.req.GoogleLoginReq;
import com.partidoya.api.dto.res.GoogleLoginRes;
import com.partidoya.api.exception.UserAlreadyExistsException;
import com.partidoya.api.model.Usuario;
import com.partidoya.api.security.dto.AuthReq;
import com.partidoya.api.security.dto.AuthRes;
import com.partidoya.api.security.dto.RegisterReq;
import com.partidoya.api.security.jwt.JwtService;
import com.partidoya.api.security.token.Token;
import com.partidoya.api.security.token.TokenService;
import com.partidoya.api.service.UserService;
import lombok.RequiredArgsConstructor;

import java.util.Collections;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.google.api.client.json.gson.GsonFactory;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;
    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    // TODO: Poner esto en una variable env
    private static final String CLIENT_ID = "1042838105011-c5p28j9cinma8kcqu6met196a2uoksh5.apps.googleusercontent.com";

    @Transactional
    public AuthRes authenticate(AuthReq authReq) {
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(authReq.email(),
                authReq.password());
        UserDetails userDetails = (UserDetails) authenticationManager.authenticate(authentication).getPrincipal();

        Token token = new Token(jwtService.getAccessToken(userDetails));
        tokenService.save(token);
        return new AuthRes(token.getToken());
    }

    @Transactional
    public AuthRes register(RegisterReq req) {
        if (userService.userExists(req.email()))
            throw new UserAlreadyExistsException("This email is already registered");

        Usuario usuario = userService.crearUsuarioCliente(req);

        Token token = new Token(jwtService.getAccessToken(usuario));
        tokenService.save(token);
        return new AuthRes(token.getToken());

    }

    public Payload verify(String idTokenString) {
        try {
            var httTransport = GoogleNetHttpTransport.newTrustedTransport();
            var jsonFactory = new GsonFactory();
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(httTransport, jsonFactory)
                    .setAudience(Collections.singletonList(CLIENT_ID))
                    .build();

            GoogleIdToken idToken = verifier.verify(idTokenString);

            if (idToken != null) {
                Payload payload = idToken.getPayload();

                // You can access user information here:
                System.out.println("User ID: " + payload.getSubject());
                System.out.println("Email: " + payload.getEmail());
                System.out.println("Email verified: " + payload.getEmailVerified());
                System.out.println("Name: " + payload.get("name"));
                System.out.println("Picture URL: " + payload.get("picture"));

                return payload;
            } else {
                System.out.println("Invalid ID token.");
                return null;
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify token", e);
        }

    }

    public GoogleLoginRes googleAuthentication(GoogleLoginReq googleLoginReq) {

        var payload = this.verify(googleLoginReq.googleToken());
        if (payload == null)
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Google token");
        try {
            UserDetails userDetails = (UserDetails) userService.findUserByEmail(payload.getEmail());

            Token token = new Token(jwtService.getAccessToken(userDetails));
            tokenService.save(token);
            return new GoogleLoginRes(token.getToken(), false);
        } catch (Exception e) {
            RegisterReq registerReq = new RegisterReq(payload.getEmail(), null);
            AuthRes registerRes = this.register(registerReq);
            return new GoogleLoginRes(registerRes.token(), true);
        }

    }
}
