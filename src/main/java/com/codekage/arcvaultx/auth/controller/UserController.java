package com.codekage.arcvaultx.auth.controller;


import com.codekage.arcvaultx.auth.DTO.RegisterRequest;
import com.codekage.arcvaultx.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest){
        String message = authService.register(registerRequest);
        return ResponseEntity.ok(message);
    }
}
