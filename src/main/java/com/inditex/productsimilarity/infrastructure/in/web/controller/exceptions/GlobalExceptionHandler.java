package com.inditex.productsimilarity.infrastructure.in.web.controller.exceptions;

import com.inditex.productsimilarity.infrastructure.in.DTO.ErrorResponseDTO;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ApiResponse(responseCode = "404", description = "Not found")
    public ResponseEntity<Object> handleNotFoundException(Exception e) {
        var msg = String.format("Not found: %s", e.getMessage());
        return ResponseEntity.status(404).body(ErrorResponseDTO.builder()
                .error("Not found")
                .message(msg)
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .build());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ApiResponse(responseCode = "400", description = "Bad request")
    public ResponseEntity<Object> handleBadRequestException(IllegalArgumentException e) {
        var msg = String.format("Bad request: %s", e.getMessage());
        return ResponseEntity.status(400).body(ErrorResponseDTO.builder()
                .error("Bad request")
                .message(msg)
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .build());
    }

    @ExceptionHandler(RuntimeException.class)
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Object> handleRuntimeException(RuntimeException e) {
        var msg = String.format("Internal server error: %s", e.getMessage());
        return ResponseEntity.status(500).body(ErrorResponseDTO.builder()
                .error("Internal server error")
                .message(msg)
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .build());
    }


}
