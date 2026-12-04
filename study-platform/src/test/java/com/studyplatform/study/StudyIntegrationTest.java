package com.studyplatform.study;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StudyIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EntityManager entityManager;

    private Long ownerId;

    @BeforeEach
    void setUp() {

        ownerId = jdbcTemplate.queryForObject(
                """
                INSERT INTO users (email, password_hash, nickname)
                VALUES (?, ?, ?)
                RETURNING id
                """,
                Long.class,
                UUID.randomUUID() + "@example.com",
                passwordEncoder.encode("TestPassword123!"),
                "StudyOwner"
        );
    }

    private String createBody(Long ownerId) {

        return """
                {
                    "ownerId": %d,
                    "title": "Java Study",
                    "description": "Java Backend Study",
                    "capacity": 5
                }
                """.formatted(ownerId);
    }

    private Long createTestStudy() throws Exception {

        MvcResult result = mockMvc.perform(
                post("/api/studies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createBody(ownerId))
        )
                .andExpect(status().isCreated())
                .andReturn();

        String location = result.getResponse()
                .getHeader("Location");

        assertNotNull(location);

        return Long.parseLong(
                location.substring(location.lastIndexOf("/") + 1)
        );
    }

    private void flushAndClear() {
        entityManager.flush();
        entityManager.clear();
    }

    // 아래에 테스트 메서드 8개를 추가할 것
    @Test
    void createStudy() throws Exception {

        mockMvc.perform(
                post("/api/studies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createBody(ownerId))
        )
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Java Study"))
                .andExpect(jsonPath("$.ownerId").value(ownerId.intValue()))
                .andExpect(jsonPath("$.ownerNickname").value("StudyOwner"))
                .andExpect(jsonPath("$.capacity").value(5))
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists())
                .andExpect(jsonPath("$.passwordHash").doesNotExist())
                .andExpect(jsonPath("$.owner").doesNotExist());
    }

    @Test
    void getStudies() throws Exception {

        Long studyId = createTestStudy();

        flushAndClear();

        mockMvc.perform(get("/api/studies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath(
                        "$[?(@.id == " + studyId + ")].title"
                ).value(
                        org.hamcrest.Matchers.hasItem("Java Study")
                ));
    }

    @Test
    void getStudy() throws Exception {

        Long studyId = createTestStudy();

        flushAndClear();

        mockMvc.perform(
                get("/api/studies/{id}", studyId)
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(studyId.intValue()))
                .andExpect(jsonPath("$.title").value("Java Study"))
                .andExpect(jsonPath("$.ownerNickname").value("StudyOwner"));
    }

    @Test
    void updateStudy() throws Exception {

        Long studyId = createTestStudy();

        String body = """
                {
                    "title": "Spring Boot Study",
                    "description": "Updated Description",
                    "capacity": 8
                }
                """;

        mockMvc.perform(
                put("/api/studies/{id}", studyId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Spring Boot Study"))
                .andExpect(jsonPath("$.capacity").value(8))
                .andExpect(jsonPath("$.ownerId").value(ownerId.intValue()));

        flushAndClear();

        String savedTitle = jdbcTemplate.queryForObject(
                "SELECT title FROM studies WHERE id = ?",
                String.class,
                studyId
        );

        assertEquals("Spring Boot Study", savedTitle);
    }

    @Test
    void rejectBlankTitle() throws Exception {

        String body = """
                {
                    "ownerId": %d,
                    "title": "",
                    "capacity": 5
                }
                """.formatted(ownerId);

        mockMvc.perform(
                post("/api/studies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
        )
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectInvalidCapacity() throws Exception {

        String body = """
                {
                    "ownerId": %d,
                    "title": "Java Study",
                    "capacity": 0
                }
                """.formatted(ownerId);

        mockMvc.perform(
                post("/api/studies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
        )
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectUnknownOwner() throws Exception {

        Long missingOwnerId = Long.MAX_VALUE;

        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE id = ?",
                Integer.class,
                missingOwnerId
        );

        assertEquals(0, count);

        mockMvc.perform(
                post("/api/studies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createBody(missingOwnerId))
        )
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteStudy() throws Exception {

        Long studyId = createTestStudy();

        mockMvc.perform(
                delete("/api/studies/{id}", studyId)
        )
                .andExpect(status().isNoContent());

        flushAndClear();

        mockMvc.perform(
                get("/api/studies/{id}", studyId)
        )
                .andExpect(status().isNotFound());

        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM studies WHERE id = ?",
                Integer.class,
                studyId
        );

        assertEquals(0, count);
    }
}