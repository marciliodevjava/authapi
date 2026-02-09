package com.marcilio.authapi.config.exceptions;

public class UnauthorizadException extends RuntimeException {
    public UnauthorizadException(String s) {
        super(s);
    }
}
