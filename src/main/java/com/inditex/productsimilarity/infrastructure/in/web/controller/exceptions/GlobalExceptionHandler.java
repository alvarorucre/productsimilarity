package com.inditex.productsimilarity.infrastructure.in.web.controller.exceptions;

import com.inditex.productsimilarity.infrastructure.in.DTO.ErrorResponseDTO;
import feign.FeignException;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/*
 * GlobalExceptionHandler
 * This class handles exceptions thrown by the application.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {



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
    public ResponseEntity<Object> handleRuntimeException(RuntimeException ex) {
        if (ex.getCause() instanceof FeignException feignEx) {
            int status = feignEx.status();
            String friendlyMessage;

            switch (status) {
                case 404:
                    friendlyMessage = "Product not found in external service.";
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(ErrorResponseDTO.builder()
                                    .error("Not Found")
                                    .message(friendlyMessage)
                                    .timestamp(LocalDateTime.now())
                                    .status(HttpStatus.NOT_FOUND.value())
                                    .build());

                default:
                    if (status >= 400 && status < 500) {
                        friendlyMessage = "Client error when calling external service.";
                        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                .body(ErrorResponseDTO.builder()
                                        .error("Bad Request")
                                        .message(friendlyMessage)
                                        .timestamp(LocalDateTime.now())
                                        .status(HttpStatus.BAD_REQUEST.value())
                                        .build());
                    } else {
                        friendlyMessage = "External service unavailable. Please try again later.";
                        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                                .body(ErrorResponseDTO.builder()
                                        .error("Bad Gateway")
                                        .message(friendlyMessage)
                                        .timestamp(LocalDateTime.now())
                                        .status(HttpStatus.BAD_GATEWAY.value())
                                        .build());
                    }
            }
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponseDTO.builder()
                        .error("Internal Server Error")
                        .message("Unexpected error occurred.")
                        .timestamp(LocalDateTime.now())
                        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                        .build());
    }



}
