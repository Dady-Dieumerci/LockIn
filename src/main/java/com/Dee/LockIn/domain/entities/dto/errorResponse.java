package com.Dee.LockIn.domain.entities.dto;

public record errorResponse(
        int status,
        String message,
        String details
) {
}
