package com.backendstudy.day42;

import jakarta.validation.constraints.NotBlank;

public record Day42UpdateTodoRequest(
    @NotBlank String title,
    boolean completed
) {
}