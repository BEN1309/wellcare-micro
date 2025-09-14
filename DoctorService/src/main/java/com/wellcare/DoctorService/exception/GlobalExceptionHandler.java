package com.wellcare.DoctorService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	// Handle all 4 custom exceptions in one method
    @ExceptionHandler({
            ResourceNotFoundException.class,
            DuplicateResourceException.class,
            InvalidRequestException.class,
            UnauthorizedActionException.class
    })
    public ResponseEntity<ApiErrorResponse> handleCustomExceptions(Exception ex, WebRequest request) {
        HttpStatus status = mapToStatus(ex);
        ApiErrorResponse errorResponse = new ApiErrorResponse(
                status.value(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(errorResponse, status);
    }

    // Global fallback
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGlobalException(Exception ex, WebRequest request) {
        ApiErrorResponse errorResponse = new ApiErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Map each exception to proper HTTP status
    private HttpStatus mapToStatus(Exception ex) {
        if (ex instanceof ResourceNotFoundException) return HttpStatus.NOT_FOUND;
        if (ex instanceof DuplicateResourceException) return HttpStatus.CONFLICT;
        if (ex instanceof InvalidRequestException) return HttpStatus.BAD_REQUEST;
        if (ex instanceof UnauthorizedActionException) return HttpStatus.UNAUTHORIZED;
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
	
}
