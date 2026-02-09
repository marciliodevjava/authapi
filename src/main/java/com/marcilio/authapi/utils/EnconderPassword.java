package com.marcilio.authapi.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class EnconderPassword {
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public String encrypt(String password) {
        return encoder.encode(password);
    }

    public boolean matches(String password, String passwordDb) {
        return encoder.matches(password, passwordDb);
    }
}
