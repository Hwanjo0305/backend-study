package com.studyplatform.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.nio.charset.StandardCharsets;
import jakarta.validation.constraints.AssertTrue;

public record UserCreateRequest (
    @NotBlank 
    @Email 
    @Size(max = 255)
    String email,

    @NotBlank 
    @Size(min = 8)
    String password,

    @NotBlank 
    @Size(max = 50)
    String nickname
) {
    @AssertTrue (message = "비밀번호는 72바이트 이하여야 합니다.")
    public boolean isPasswordLengthValid() {
        return password == null || password.getBytes(StandardCharsets.UTF_8).length <= 72;
    }
}
