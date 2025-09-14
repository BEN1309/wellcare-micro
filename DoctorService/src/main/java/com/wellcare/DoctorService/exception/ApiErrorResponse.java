package com.wellcare.DoctorService.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiErrorResponse {
	
	private int status;
    private String message;
    private String path;
    private LocalDateTime timestamp = LocalDateTime.now();
	
 // Add this constructor
    public ApiErrorResponse(int status, String message, String path) {
        this.status = status;
        this.message = message;
        this.path = path;
        this.timestamp = LocalDateTime.now(); // auto-set timestamp
    }
}
