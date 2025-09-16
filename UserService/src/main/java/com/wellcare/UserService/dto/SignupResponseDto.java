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
public class SignupResponseDto {
	
	private Long id;
    private String name;
    private String email;
    private String username;
    private Role role;

    // Optional: if you want to auto-login after signup
    private String token; 
}
