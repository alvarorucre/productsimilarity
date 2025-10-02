package com.inditex.productsimilarity.infrastructure.in.web.controller.exceptions;

import com.inditex.productsimilarity.infrastructure.in.DTO.ErrorResponseDTO;
import feign.FeignException;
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
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        if (ex.getCause() instanceof FeignException) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("External service error: " + ex.getCause().getMessage());
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Internal server error");
    }

}
