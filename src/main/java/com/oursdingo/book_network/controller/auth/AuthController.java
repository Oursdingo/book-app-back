package com.oursdingo.book_network.controller.auth;

import com.oursdingo.book_network.dto.AuthenticationRequest;
import com.oursdingo.book_network.dto.AuthenticationResponse;
import com.oursdingo.book_network.dto.RegistrationRequest;
import com.oursdingo.book_network.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication and Authorization APIs")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseEntity<?> register(@RequestBody @Valid RegistrationRequest request) {
        // Registration logic goes here
        authService.register(request);
        return ResponseEntity.accepted().build();
    }
    @PostMapping("/authenticate")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody @Valid AuthenticationRequest request) {

        return ResponseEntity.ok(authService.authenticate(request));
    }
    @GetMapping("/activate-account")
    public void confirm(@RequestParam("token") String token) {
        authService.activateAccount(token);
    }

}
