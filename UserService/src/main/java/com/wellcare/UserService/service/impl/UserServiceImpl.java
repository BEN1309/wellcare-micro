package com.wellcare.UserService.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.wellcare.UserService.dto.UserDto;
import com.wellcare.UserService.entity.User;
import com.wellcare.UserService.exception.DuplicateResourceException;
import com.wellcare.UserService.exception.ResourceNotFoundException;
import com.wellcare.UserService.repository.UserRepository;
import com.wellcare.UserService.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	
	// ===== Mapper =====
    private User mapToEntity(UserDto dto) {
        return User.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .username(dto.getUsername())
                .password(dto.getPassword())
                .role(dto.getRole())
                .build();
    }

    private UserDto mapToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .username(user.getUsername())
                .password(user.getPassword())
                .role(user.getRole())
                .build();
    }
	
	
	@Override
	public UserDto createUser(UserDto userDto) {
		if (userRepository.existsByUsername(userDto.getUsername())) {
            throw new DuplicateResourceException("Username already exists: " + userDto.getUsername());
        }
        User user = mapToEntity(userDto);
        User saved = userRepository.save(user);
        return mapToDto(saved);
	}

	@Override
	public UserDto getUserById(Long id) {
		User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID " + id));
        return mapToDto(user);
	}

	@Override
	public List<UserDto> getAllUsers() {
		return userRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
	}
	
	
	@Override
	public UserDto getUserByEmail(String email) {
		 User user = userRepository.findByEmail(email)
		            .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
		    return mapToDto(user);
	}

	@Override
	public UserDto getUserByUsername(String username) {
		User user = userRepository.findByUsername(username)
	            .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
	    return mapToDto(user);
	}
	
	@Override
	public UserDto updateUser(Long id, UserDto userDto) {
		 User existing = userRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID " + id));

	        existing.setName(userDto.getName());
	        existing.setEmail(userDto.getEmail());
	        existing.setUsername(userDto.getUsername());
	        existing.setPassword(userDto.getPassword());
	        existing.setRole(userDto.getRole());

	        User updated = userRepository.save(existing);
	        return mapToDto(updated);
	}

	@Override
	public void deleteUser(Long id) {
		User existing = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID " + id));
        userRepository.delete(existing);
	}

	

	

}
