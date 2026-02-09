package com.marcilio.authapi.controller;

import com.marcilio.authapi.config.token.MyToken;
import com.marcilio.authapi.dto.request.UserDto;
import com.marcilio.authapi.service.impl.IMyToken;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("login")
public class LoginController {
    private IMyToken iMyToken;

    public LoginController(IMyToken iMyToken){
        this.iMyToken = iMyToken;
    }

    @PostMapping
    public ResponseEntity<MyToken> login(@RequestBody UserDto dto){
        return ResponseEntity.ok(this.iMyToken.userLogin(dto));
    }
}
