package com.backendstudy.day41;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface Day41TodoRepository extends JpaRepository<Day41Todo, Long> {
    List<Day41Todo> findByCompleted(boolean completed);

    List<Day41Todo> findByTitleContaining(String keyword);

    List<Day41Todo> findAllByOrderByIdDesc();

    long countByCompleted(boolean completed);

    Page<Day41Todo> findByCompleted(boolean completed, Pageable pageable);    
}
