package com.nerv.magi.service;

import com.nerv.magi.dto.LoginRequest;
import com.nerv.magi.dto.LoginResponse;
import com.nerv.magi.entity.Operator;
import com.nerv.magi.repository.OperatorRepository;
import com.nerv.magi.security.JwtTokenProvider;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final OperatorRepository repository;
    private final JwtTokenProvider jwtTokenProvider;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(OperatorRepository repository, JwtTokenProvider jwtTokenProvider) {
        this.repository = repository;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public LoginResponse login(LoginRequest request) {
        Operator operator = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(request.getPassword(), operator.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtTokenProvider.generateToken(
                operator.getEmail(),
                operator.getClearance(),
                operator.getPilotId()
        );

        return new LoginResponse(
                token,
                operator.getClearance(),
                operator.getPilotId(),
                86400L
        );
    }
}
