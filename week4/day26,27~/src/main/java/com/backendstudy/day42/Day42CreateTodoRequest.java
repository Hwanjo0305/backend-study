package com.backendstudy.day42;

import jakarta.validation.constraints.NotBlank;

public record Day42CreateTodoRequest(
    @NotBlank(message = "제목은 필수입니다.")
    String title
) {

}
