package com.smarthostel.backend.controller;

import com.smarthostel.backend.dto.GreetingRequest;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/greetings")
public class GreetingController {

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> greet(@Valid @RequestBody GreetingRequest request) {
        return Map.of(
                "message", "Welcome to Smart Hostel, " + request.name() + "!"
        );
    }
}
