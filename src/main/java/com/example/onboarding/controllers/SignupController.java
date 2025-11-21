package com.example.onboarding.controllers;

import com.example.onboarding.models.SignupRequest;
import com.example.onboarding.service.SignupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/signup")
@CrossOrigin(origins = "*")
public class SignupController {
    private final SignupService signupService;
    public SignupController(SignupService signupService) {
        this.signupService = signupService;
    }

    @PostMapping
    public ResponseEntity<Void> signup(@RequestBody SignupRequest request) {
        signupService.signup(request);
        return ResponseEntity.ok().build();
    }
}
