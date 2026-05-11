package com.mobiledisciplina.service;

import com.mobiledisciplina.dto.LoginRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {

    private static final String VALID_EMAIL = "usuario@esoft.com";
    private static final String VALID_PASSWORD = "Abc123";

    public String authenticate(LoginRequest request) {
        if (isValidCredentials(request)) {
            return UUID.randomUUID().toString();
        }
        return null;
    }

    private boolean isValidCredentials(LoginRequest request) {
        return VALID_EMAIL.equals(request.getEmail()) &&
               VALID_PASSWORD.equals(request.getPassword());
    }

}
