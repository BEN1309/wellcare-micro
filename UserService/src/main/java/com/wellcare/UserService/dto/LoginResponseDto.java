package com.wellcare.UserService.dto;

import com.wellcare.UserService.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponseDto {
	
	private Long id;
    private String name;
    private String email;
    private String username;
    private Role role;

    // 🔹 JWT token returned after successful login
    private String token;
	
}
