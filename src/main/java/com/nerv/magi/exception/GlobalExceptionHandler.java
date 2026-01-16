package com.nerv.magi.exception;

import com.nerv.magi.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InsufficientClearanceException.class)
    public ResponseEntity<ErrorResponse> clearance(InsufficientClearanceException ex, HttpServletRequest req) {
        return ResponseEntity.status(FORBIDDEN)
                .body(new ErrorResponse(ex.getMessage(), FORBIDDEN.value(), req.getRequestURI()));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> runtime(RuntimeException ex, HttpServletRequest req) {
        return ResponseEntity.status(UNAUTHORIZED)
                .body(new ErrorResponse(ex.getMessage(), UNAUTHORIZED.value(), req.getRequestURI()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> any(Exception ex, HttpServletRequest req) {
        return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Internal error", INTERNAL_SERVER_ERROR.value(), req.getRequestURI()));
    }
}
