package com.wellcare.UserService.service;

import com.wellcare.UserService.dto.LoginRequestDto;
import com.wellcare.UserService.dto.LoginResponseDto;
import com.wellcare.UserService.dto.SignupRequestDto;
import com.wellcare.UserService.dto.SignupResponseDto;

public interface AuthService {
	
	SignupResponseDto signup(SignupRequestDto signupRequest);

    LoginResponseDto login(LoginRequestDto loginRequest);
	
}
