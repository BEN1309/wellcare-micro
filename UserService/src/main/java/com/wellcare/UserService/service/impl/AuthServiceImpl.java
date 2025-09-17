package com.wellcare.UserService.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wellcare.UserService.dto.LoginRequestDto;
import com.wellcare.UserService.dto.LoginResponseDto;
import com.wellcare.UserService.dto.SignupRequestDto;
import com.wellcare.UserService.dto.SignupResponseDto;
import com.wellcare.UserService.entity.User;
import com.wellcare.UserService.event.DoctorRegisteredEvent;
import com.wellcare.UserService.exception.DuplicateResourceException;
import com.wellcare.UserService.kafka.DoctorRegistrationProducer;
import com.wellcare.UserService.repository.UserRepository;
import com.wellcare.UserService.security.JwtUtil;
import com.wellcare.UserService.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
	
	private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final DoctorRegistrationProducer doctorRegistrationProducer;
	
	
	 @Override
	    public SignupResponseDto signup(SignupRequestDto signupRequest) {
		// Check duplicate username/email
	        if (userRepository.existsByUsername(signupRequest.getUsername())) {
	            throw new DuplicateResourceException("Username already exists: " + signupRequest.getUsername());
	        }
	        if (userRepository.existsByEmail(signupRequest.getEmail())) {
	            throw new DuplicateResourceException("Email already exists: " + signupRequest.getEmail());
	        }

	        // Encrypt password
	        String encodedPassword = passwordEncoder.encode(signupRequest.getPassword());

	        // Save user
	        User user = User.builder()
	                .name(signupRequest.getName())
	                .email(signupRequest.getEmail())
	                .username(signupRequest.getUsername())
	                .password(encodedPassword)
	                .role(signupRequest.getRole())
	                .build();

	        userRepository.save(user);

	        // 🔹 If role is DOCTOR, send Kafka event
	        if (user.getRole().name().equals("DOCTOR")) {
	            DoctorRegisteredEvent event = DoctorRegisteredEvent.builder()
	                    .userId(user.getId())
	                    .name(user.getName())
	                    .email(user.getEmail())
	                    .username(user.getUsername())
	                    .build();
	            doctorRegistrationProducer.sendDoctorRegisteredEvent(event);
	        }

	        // Generate JWT token (auto-login)
	        String token = jwtUtil.generateToken(user.getUsername());

	        // Build response
	        return SignupResponseDto.builder()
	                .id(user.getId())
	                .name(user.getName())
	                .username(user.getUsername())
	                .email(user.getEmail())
	                .role(user.getRole())
	                .token(token)
	                .build();
	    }


	    @Override
	    public LoginResponseDto login(LoginRequestDto loginRequest) {
	        // Authenticate credentials
	        authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        loginRequest.getUsernameOrEmail(),
	                        loginRequest.getPassword()
	                )
	        );

	        // Load user from DB
	        User user = userRepository.findByUsername(loginRequest.getUsernameOrEmail())
	                .or(() -> userRepository.findByEmail(loginRequest.getUsernameOrEmail()))
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        // Generate JWT token
	        String token = jwtUtil.generateToken(user.getUsername());

	        return LoginResponseDto.builder()
	                .id(user.getId())
	                .name(user.getName())
	                .username(user.getUsername())
	                .email(user.getEmail())
	                .role(user.getRole())
	                .token(token)
	                .build();
	    }

}
