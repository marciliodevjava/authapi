package com.marcilio.authapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleController {

    @GetMapping("open")
    public String open(){
        return "OPEN";
    }
    @GetMapping("restricted")
    public String restricted(){
        return "RESTRICTED";
    }
}
