package com.SpringSecurity.Auth_app.exceptions;

import java.time.Instant;

public record ErrorResponse(
        int status,
        String message,
        boolean success,
        Instant timestamp
) {
}