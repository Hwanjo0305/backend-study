package com.backendstudy.day41;

import java.util.List;

import com.backendstudy.day26.Day26Application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Day26Application.class)
@Transactional
public class Day41TodoRepositoryTest {

    @Autowired
    private Day41TodoRepository repository;

    @BeforeEach
    void setUp() {

        repository.deleteAll();

        repository.saveAll(List.of(
            new Day41Todo("Java Study", false),
            new Day41Todo("Spring Boot Study", true),
            new Day41Todo("Java Algorithm", false),
            new Day41Todo("PostgreSQL Study", true),
            new Day41Todo("JPA Study", false)
        ));
    }

    @Test
    void findByCompletedTest() {

        List<Day41Todo> todos =
            repository.findByCompleted(false);

        assertEquals(3, todos.size());

        assertTrue(todos.stream()
                .allMatch(todo ->
                    todo != null && !todo.isCompleted()));
    }

    @Test
    void searchByTitleTest() {

        List<Day41Todo> todos =
            repository.findByTitleContaining("Java");

        assertEquals(2, todos.size());

        assertTrue(todos.stream()
                .allMatch(todo ->
                    todo.getTitle().contains("Java")));
    }

    @Test
    void countByCompletedTest() {

        assertEquals(2L,
            repository.countByCompleted(true));

        assertEquals(3L,
            repository.countByCompleted(false));
    }

    @Test
    void sortingTest() {

        List<Day41Todo> todos =
            repository.findAllByOrderByIdDesc();

        assertEquals(5, todos.size());

        for (int i = 0; i < todos.size() - 1; i++) {

            assertTrue(
                todos.get(i).getId() >
                todos.get(i + 1).getId()
            );
        }
    }

    @Test
    void paginationTest() {

        PageRequest request = PageRequest.of(
            0, 2, Sort.by("id").descending()
        );

        Page<Day41Todo> page =
            repository.findByCompleted(false, request);

        assertEquals(2, page.getContent().size());
        assertEquals(3L, page.getTotalElements());
        assertEquals(2, page.getTotalPages());

        assertTrue(page.isFirst());
        assertFalse(page.isLast());

        assertEquals(
            "JPA Study",
            page.getContent().get(0).getTitle()
        );
    }
}
