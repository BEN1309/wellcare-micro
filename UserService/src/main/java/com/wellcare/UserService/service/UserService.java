package com.wellcare.UserService.service;

import java.util.List;

import com.wellcare.UserService.dto.UserDto;

public interface UserService {
	
	UserDto createUser(UserDto userDto);
	
    UserDto getUserById(Long id);
    
    List<UserDto> getAllUsers();
    
    UserDto updateUser(Long id, UserDto userDto);
    
    void deleteUser(Long id);

	UserDto getUserByEmail(String email);

	UserDto getUserByUsername(String username);
	
}
