package com.matiasbarraza.tasksapp.domain.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        Integer status,
        String message,
        String details,
        LocalDateTime timestamp
) {}
