package com.ipizza.bff.controller;

import com.ipizza.bff.client.AuthClient;
import com.ipizza.bff.dto.BffDtos.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Duration;

@RestController
@RequestMapping("/bff/auth")
public class AuthBffController {

    private final AuthClient authClient;

    public AuthBffController(AuthClient authClient) {
        this.authClient = authClient;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthStatusResponse> login(@RequestBody LoginRequest request) {
        TokenResponse token = authClient.login(request);
        return buildCookieResponse(token.accessToken(), request.email());
    }

    @PostMapping("/register")
    public ResponseEntity<AuthStatusResponse> register(@RequestBody RegisterRequest request) {
        TokenResponse token = authClient.register(request);
        return buildCookieResponse(token.accessToken(), request.email());
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        ResponseCookie cleanCookie = ResponseCookie.from("IPIZZA_TOKEN", "")
                .httpOnly(true)
                .path("/")
                .maxAge(0)
                .build();
        return ResponseEntity.noContent().header(HttpHeaders.SET_COOKIE, cleanCookie.toString()).build();
    }

    private ResponseEntity<AuthStatusResponse> buildCookieResponse(String jwt, String email) {
        ResponseCookie cookie = ResponseCookie.from("IPIZZA_TOKEN", jwt)
                .httpOnly(true)
                .path("/")
                .maxAge(Duration.ofHours(1))
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new AuthStatusResponse(true, email));
    }
}
