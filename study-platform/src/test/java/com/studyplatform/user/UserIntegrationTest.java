package com.studyplatform.user;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UserIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private final String email =
            "test-" + UUID.randomUUID() + "@example.com";

    private final String password = "Study123!";

    private ResultActions signup(
            String email, String password, String nickname)
            throws Exception {

        String body = """
                {
                    "email": "%s",
                    "password": "%s",
                    "nickname": "%s"
                }
                """.formatted(email, password, nickname);

        return mockMvc.perform(
            post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body)
        );
    }

    // 1. 정상 회원가입 및 비밀번호 해싱 검증
    @Test
    void signupSuccess() throws Exception {

        signup(email, password, "TestUser")
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").isNumber())
            .andExpect(jsonPath("$.email").value(email))
            .andExpect(jsonPath("$.nickname").value("TestUser"))
            .andExpect(jsonPath("$.password").doesNotExist())
            .andExpect(jsonPath("$.passwordHash").doesNotExist());

        String savedHash = jdbcTemplate.queryForObject(
            "SELECT password_hash FROM users WHERE email = ?",
            String.class,
            email
        );

        assertNotEquals(password, savedHash);
        assertTrue(passwordEncoder.matches(password, savedHash));
    }

    // 2. 정상 회원 조회
    @Test
    void getUserSuccess() throws Exception {

        signup(email, password, "TestUser")
            .andExpect(status().isCreated());

        Long id = jdbcTemplate.queryForObject(
            "SELECT id FROM users WHERE email = ?",
            Long.class,
            email
        );

        mockMvc.perform(get("/api/users/" + id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.email").value(email))
            .andExpect(jsonPath("$.nickname").value("TestUser"))
            .andExpect(jsonPath("$.password").doesNotExist())
            .andExpect(jsonPath("$.passwordHash").doesNotExist());
    }

    // 3. 중복 이메일 가입
    @Test
    void duplicateEmail() throws Exception {

        signup(email, password, "TestUser")
            .andExpect(status().isCreated());

        signup(email, password, "AnotherUser")
            .andExpect(status().isConflict());

        Long count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE email = ?",
            Long.class,
            email
        );

        assertEquals(1L, count);
    }

    // 4. 잘못된 이메일
    @Test
    void invalidEmail() throws Exception {

        signup("wrong-email", password, "TestUser")
            .andExpect(status().isBadRequest());
    }

    // 5. 짧은 비밀번호
    @Test
    void shortPassword() throws Exception {

        signup(email, "1234", "TestUser")
            .andExpect(status().isBadRequest());
    }

    // 6. 빈 닉네임
    @Test
    void blankNickname() throws Exception {

        signup(email, password, "")
            .andExpect(status().isBadRequest());
    }

    // 7. 72바이트 초과 비밀번호
    @Test
    void longPassword() throws Exception {

        signup(email, "a".repeat(73), "TestUser")
            .andExpect(status().isBadRequest());
    }

    // 8. 존재하지 않는 회원 조회
    @Test
    void userNotFound() throws Exception {

        mockMvc.perform(get("/api/users/" + Long.MAX_VALUE))
            .andExpect(status().isNotFound());
    }
}