package com.backendstudy.day41;

import java.util.List;

import com.backendstudy.day26.Day26Application;
import com.backendstudy.day40.Day40User;
import com.backendstudy.day40.Day40Todo;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = Day26Application.class, properties = "spring.jpa.show-sql=true")

@Transactional 
public class Day41NPlusOneTest {
    @Autowired 
    private EntityManager em;

    @Test 
    void compareNPlusOneAndFetchJoin() {
        // 1. 테스트용 User 생성
        Day40User user1 = new Day40User("User1");
        Day40User user2 = new Day40User("User2");
        Day40User user3 = new Day40User("User3");   

        em.persist(user1);
        em.persist(user2);
        em.persist(user3);

        // 2. 각 User에 연결된 Todo 생성
        Day40Todo todo1 = new Day40Todo("Java",user1);
        Day40Todo todo2 = new Day40Todo("Spring",user2);
        Day40Todo todo3 = new Day40Todo("JPA",user3);

        em.persist(todo1);
        em.persist(todo2);
        em.persist(todo3);

        em.flush();

        List<Long> ids = List.of(todo1.getId(), todo2.getId(), todo3.getId());
        em.clear();

        // 3. 일반조회 - N+1 문제
        System.out.println("===== N+1 START =====");
        List<Day40Todo> todos = em.createQuery(
            "SELECT t from Day40Todo t " +
            "WHERE t.id IN :ids ORDER BY t.id",
            Day40Todo.class)
        .setParameter("ids",ids)
        .getResultList();

        for(Day40Todo todo : todos) {
            System.out.println(todo.getTitle() + " : " + todo.getUser().getNickname());
        }

        assertEquals(3, todos.size());

        System.out.println("===== N+1 END =====");

        em.clear();

        // 4. Fetch Join을 사용한 조회
        System.out.println("===== Fetch Join START =====");
        List<Day40Todo> fetchedTodos = em.createQuery(
            "SELECT t from Day40Todo t " +
            "JOIN FETCH t.user " +
            "WHERE t.id IN :ids ORDER BY t.id",
            Day40Todo.class)
        .setParameter("ids",ids)
        .getResultList();

        for (Day40Todo todo : fetchedTodos) {
            System.out.println(todo.getTitle() + " : " + todo.getUser().getNickname());
        }

        assertEquals(3, fetchedTodos.size());

        System.out.println("===== FETCH JOIN END =====");
    }
}
