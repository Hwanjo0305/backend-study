package com.backendstudy.day42;

import com.backendstudy.day26.Day26Application;
import com.jayway.jsonpath.JsonPath;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
    classes = Day26Application.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class Day42TodoIntegrationTest {

    @Value("${local.server.port}")
    private int port;

    @Autowired
    private Day42TodoRepository repository;

    private final HttpClient client = HttpClient.newHttpClient();

    private Long testTodoId;

    // HTTP 요청을 보내는 공통 메서드
    private HttpResponse<String> request(
            String method, String path, String body
    ) throws Exception {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                    "http://localhost:" + port + path
                ))
                .header("Content-Type", "application/json")
                .method(
                    method,
                    body == null
                        ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofString(body)
                )
                .build();

        return client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );
    }

    // 테스트용 Todo 생성
    private Long createTestTodo() throws Exception {

        HttpResponse<String> response = request(
            "POST",
            "/day42/todos",
            """
            {"title":"Integration Test"}
            """
        );

        assertEquals(201, response.statusCode());

        Number id = JsonPath.read(response.body(), "$.id");

        testTodoId = id.longValue();

        return testTodoId;
    }

    // 테스트 종료 후 테스트용 데이터만 삭제
    @AfterEach
    void cleanup() {
        if (testTodoId != null) {
            repository.deleteById(testTodoId);
        }
    }

    // 테스트 1: 전체 CRUD
    @Test
    void crudTest() throws Exception {

        // CREATE
        Long id = createTestTodo();

        assertTrue(repository.existsById(id));

        // READ - 전체 조회
        var listResponse = request(
            "GET", "/day42/todos", null
        );

        assertEquals(200, listResponse.statusCode());

        List<Number> ids = JsonPath.read(
            listResponse.body(), "$[*].id"
        );

        assertTrue(ids.stream()
                .anyMatch(n -> n.longValue() == id));

        // READ - 개별 조회
        var getResponse = request(
            "GET", "/day42/todos/" + id, null
        );

        assertEquals(200, getResponse.statusCode());

        assertEquals(
            "Integration Test",
            JsonPath.read(getResponse.body(), "$.title")
        );

        // UPDATE
        var updateResponse = request(
            "PUT",
            "/day42/todos/" + id,
            """
            {
                "title":"Updated Todo",
                "completed":true
            }
            """
        );

        assertEquals(200, updateResponse.statusCode());

        Day42Todo updated = repository.findById(id)
                .orElseThrow();

        assertEquals("Updated Todo", updated.getTitle());
        assertTrue(updated.isCompleted());

        // DELETE
        var deleteResponse = request(
            "DELETE", "/day42/todos/" + id, null
        );

        assertEquals(204, deleteResponse.statusCode());
        assertFalse(repository.existsById(id));

        // 삭제 이후 조회
        var notFoundResponse = request(
            "GET", "/day42/todos/" + id, null
        );

        assertEquals(404, notFoundResponse.statusCode());
    }

    // 테스트 2: 잘못된 생성 요청
    @Test
    void createInvalidTodoTest() throws Exception {

        long before = repository.count();

        var response = request(
            "POST",
            "/day42/todos",
            """
            {"title":""}
            """
        );

        assertEquals(400, response.statusCode());
        assertEquals(before, repository.count());
    }

    // 테스트 3: 잘못된 수정 요청
    @Test
    void updateInvalidTodoTest() throws Exception {

        Long id = createTestTodo();

        var response = request(
            "PUT",
            "/day42/todos/" + id,
            """
            {
                "title":"",
                "completed":true
            }
            """
        );

        assertEquals(400, response.statusCode());

        Day42Todo todo = repository.findById(id)
                .orElseThrow();

        assertEquals("Integration Test", todo.getTitle());
        assertFalse(todo.isCompleted());
    }

    // 테스트 4: 존재하지 않는 Todo 조회
    @Test
    void todoNotFoundTest() throws Exception {

        var response = request(
            "GET", "/day42/todos/-1", null
        );

        assertEquals(404, response.statusCode());

        assertEquals(
            "TODO_NOT_FOUND",
            JsonPath.read(response.body(), "$.error")
        );
    }
}