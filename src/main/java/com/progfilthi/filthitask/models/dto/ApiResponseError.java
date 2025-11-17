package com.progfilthi.filthitask.models.dto;

import java.time.LocalDateTime;

public record ApiResponseError(
        String message,
        String path,
        int status,
        LocalDateTime timestamps
) {
}
