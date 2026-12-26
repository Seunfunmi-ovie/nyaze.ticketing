package ng.nyaze.ticketing.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ng.nyaze.ticketing.dtos.requests.LoginUserRequest;
import ng.nyaze.ticketing.dtos.requests.RegisterUserRequest;
import ng.nyaze.ticketing.dtos.responses.LoginUserResponse;
import ng.nyaze.ticketing.dtos.responses.RegisterUserResponse;
import ng.nyaze.ticketing.services.LoginUserService;
import ng.nyaze.ticketing.services.RegisterUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final RegisterUserService registerUserService;
    private final LoginUserService loginUserService;

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> registerUser(@Valid @RequestBody RegisterUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(registerUserService.registerUser(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginUserResponse> loginUser(@Valid @RequestBody LoginUserRequest request) {
        return ResponseEntity.ok(loginUserService.loginUser(request));
    }
}