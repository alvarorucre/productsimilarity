package com.inditex.productsimilarity.infrastructure.in.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/*
 * ErrorResponseDTO
 * This class represents the DTO for the ErrorResponse entity.
 */
@Builder
@AllArgsConstructor
@Getter
public class ErrorResponseDTO {
    private String error;
    private String message;
    private final LocalDateTime timestamp;
    private final int status;

}
