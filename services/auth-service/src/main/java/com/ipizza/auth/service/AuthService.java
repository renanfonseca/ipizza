package com.ipizza.auth.service;

import com.ipizza.auth.dto.AuthResponse;
import com.ipizza.auth.dto.LoginRequest;
import com.ipizza.auth.dto.RegisterRequest;
import com.ipizza.auth.model.User;
import com.ipizza.auth.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public AuthResponse register(RegisterRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado.");
        }
        var user = new User(
            request.name(),
            request.email(),
            passwordEncoder.encode(request.password()),
            "ROLE_CUSTOMER"
        );
        repository.save(user);
        return new AuthResponse(tokenService.generateToken(user), "Bearer", 3600);
    }

    public AuthResponse login(LoginRequest request) {
        var user = repository.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas."));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas.");
        }

        return new AuthResponse(tokenService.generateToken(user), "Bearer", 3600);
    }
}
