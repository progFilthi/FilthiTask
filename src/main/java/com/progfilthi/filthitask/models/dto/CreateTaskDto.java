package com.progfilthi.filthitask.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskDto(
        @NotBlank(message = "Title is required.")
        @Size(min = 3, message = "Title should be at least 3 characters.")
        String title,

        @Size(max = 500, message = "Description has a maximum characters of 500.")
        String description
) {
}
