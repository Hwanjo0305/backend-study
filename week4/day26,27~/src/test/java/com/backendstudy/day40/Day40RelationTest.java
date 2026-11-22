
package com.backendstudy.day40;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import com.backendstudy.day26.Day26Application;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = Day26Application.class)
@Transactional
class Day40RelationTest {

    @Autowired
    private Day40UserRepository userRepository;

    @Autowired
    private Day40TodoRepository todoRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void userTodoRelationTest() {

        // 1. 사용자 저장
        Day40User user = new Day40User("윤환");
        user = userRepository.saveAndFlush(user);

        // 2. 사용자에게 Todo 두 개 연결
        Day40Todo todo1 =
                new Day40Todo("Java 공부", user);

        Day40Todo todo2 =
                new Day40Todo("Spring 공부", user);

        todoRepository.save(todo1);
        todoRepository.save(todo2);
        todoRepository.flush();

        // 3. 영속성 컨텍스트 초기화
        entityManager.clear();

        // 4. DB에서 사용자 다시 조회
        Day40User foundUser =
                userRepository.findById(user.getId())
                        .orElseThrow();

        // 5. 연결된 Todo 개수 검증
        assertEquals(2, foundUser.getTodos().size());

        // 6. Todo의 사용자 FK 관계 검증
        Day40Todo foundTodo =
                todoRepository.findById(todo1.getId())
                        .orElseThrow();

        assertEquals(user.getId(),
                foundTodo.getUser().getId());

        System.out.println("Day40 연관관계 테스트 성공!");
    }
}
