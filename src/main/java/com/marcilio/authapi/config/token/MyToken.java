package com.marcilio.authapi.config.token;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.marcilio.authapi.model.UserModel;

import java.util.Date;

@JsonPropertyOrder({
        "name",
        "email",
        "token",
        "generationToken",
        "expiretionToken"
})
public class MyToken {
    private String name;
    private String email;
    private String token;
    private String generationToken;
    private String expiretionToken;

    public MyToken(String token, UserModel user, String expiretion) {
        this.name = user.getName();
        this.email = user.getEmail();
        this.token = token;
        this.generationToken = String.valueOf(new Date());
        this.expiretionToken = expiretion;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getToken() {
        return token;
    }

    public String getExpiretionToken() {
        return expiretionToken;
    }

    public String getGenerationToken() {
        return generationToken;
    }
}
