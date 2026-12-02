package com.studyplatform.repository;

import java.util.UUID;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import com.studyplatform.user.entity.User;
import com.studyplatform.user.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;

    private User createTestUser() {
        return new User(
            UUID.randomUUID() + "@example.com",
            "dummy-test-hash",
            "테스트학생"
        );
    }

    // 1. 회원 저장 테스트
    @Test
    void saveUserTest() {

        User user = createTestUser();

        assertNull(user.getId());
        assertNull(user.getCreatedAt());

        User saved = userRepository.saveAndFlush(user);

        assertNotNull(saved.getId());
        assertNotNull(saved.getCreatedAt());
        assertEquals("테스트학생", saved.getNickname());
    }

    // 2. 회원 조회 테스트
    @Test
    void findUserTest() {

        User saved = userRepository.saveAndFlush(
            createTestUser()
        );

        entityManager.clear();

        User found = userRepository.findById(saved.getId())
            .orElseThrow();

        assertEquals(saved.getEmail(), found.getEmail());

        User foundByEmail = userRepository
            .findByEmail(saved.getEmail())
            .orElseThrow();

        assertEquals(saved.getId(), foundByEmail.getId());
    }

    // 3. 이메일 존재 여부 테스트
    @Test
    void existsByEmailTest() {

        User user = createTestUser();

        assertFalse(
            userRepository.existsByEmail(user.getEmail())
        );

        userRepository.saveAndFlush(user);

        assertTrue(
            userRepository.existsByEmail(user.getEmail())
        );
    }

    // 4. 중복 이메일 저장 방지 테스트
    @Test
    void duplicateEmailTest() {

        User first = createTestUser();

        userRepository.saveAndFlush(first);

        User second = new User(
            first.getEmail(),
            "dummy-test-hash",
            "다른학생"
        );

        assertThrows(
            DataIntegrityViolationException.class,
            () -> userRepository.saveAndFlush(second)
        );
    }
}