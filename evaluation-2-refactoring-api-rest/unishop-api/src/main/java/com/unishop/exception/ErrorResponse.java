package com.unishop.exception;

import java.time.LocalDateTime;
import java.util.List;

/** Format d'erreur unique de toute l'API. */
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        List<String> details) {
}
