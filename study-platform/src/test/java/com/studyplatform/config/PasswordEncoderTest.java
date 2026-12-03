package com.studyplatform.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class PasswordEncoderTest {
    private final PasswordEncoder encoder = new PasswordConfig().passwordEncoder();

    @Test
    void passwordHashTest() {
        String password = "Study123!";
        
        String hash1 = encoder.encode(password);
        String hash2 = encoder.encode(password);

        System.out.println("원본: " + password);
        System.out.println("Hash1: " + hash1);
        System.out.println("Hash2: " + hash2);

        assertNotEquals(password, hash2);

        assertNotEquals(hash1, hash2);

        assertTrue(encoder.matches(password, hash1));

        assertTrue(encoder.matches(password, hash2));

        assertFalse(encoder.matches("WrongPassword", hash1));
    }
}
