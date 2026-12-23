package ng.nyaze.ticketing.controllers;

import jakarta.validation.Valid;

import ng.nyaze.ticketing.dtos.requests.RegisterUserRequest;
import ng.nyaze.ticketing.dtos.responses.RegisterUserResponse;
import ng.nyaze.ticketing.services.RegisterUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")

public class UserController {
    private final RegisterUserService registerUserService;


    public UserController(RegisterUserService registerUserService) {
        this.registerUserService = registerUserService;
    }


    @PostMapping("/register")

    public ResponseEntity<RegisterUserResponse> registerUser(@Valid @RequestBody RegisterUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registerUserService.registerUser(request));

    }
}