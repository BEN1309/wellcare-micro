package com.wellcare.UserService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wellcare.UserService.dto.LoginRequestDto;
import com.wellcare.UserService.dto.LoginResponseDto;
import com.wellcare.UserService.dto.SignupRequestDto;
import com.wellcare.UserService.dto.SignupResponseDto;
import com.wellcare.UserService.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	// 🔹 Signup endpoint (auto-login via JWT)
	@PostMapping("/signup")
	public ResponseEntity<SignupResponseDto> signup(@Valid @RequestBody SignupRequestDto signupRequest) {
		SignupResponseDto response = authService.signup(signupRequest);
		return ResponseEntity.ok(response);
	}

	// 🔹 Login endpoint (return JWT)
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequest) {
		LoginResponseDto response = authService.login(loginRequest);
		return ResponseEntity.ok(response);
	}

}
