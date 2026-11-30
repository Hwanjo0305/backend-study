package com.backendstudy.day42;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Day42TodoRepository
        extends JpaRepository<Day42Todo, Long> {
}