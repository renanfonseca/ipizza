package com.ipizza.bff.client;

import com.ipizza.bff.dto.BffDtos.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/auth")
public interface AuthClient {

    @PostExchange("/login")
    TokenResponse login(@RequestBody LoginRequest request);

    @PostExchange("/register")
    TokenResponse register(@RequestBody RegisterRequest request);
}
