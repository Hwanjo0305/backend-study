package com.studyplatform.study.dto;

import jakarta.validation.constraints.*;

public record StudyCreateRequest(
    @NotNull 
    @Positive 
    Long ownerId,

    @NotBlank 
    @Size(max = 100)
    String title,

    String description,

    @NotNull 
    @Min(1)
    Integer capacity
) {
    
}
