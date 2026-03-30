package com.smarthostel.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class HelloController {
    

    @GetMapping("/")
    public String helloguys(){
        return "Hello";
    }
}
