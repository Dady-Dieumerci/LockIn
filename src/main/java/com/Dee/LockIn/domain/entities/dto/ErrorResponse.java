package com.Dee.LockIn.domain.entities.dto;

public record ErrorResponse(
        int status,
        String message,
        String details
) {
}
