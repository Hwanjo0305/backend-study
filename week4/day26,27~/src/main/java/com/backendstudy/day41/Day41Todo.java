package com.backendstudy.day41;

import jakarta.persistence.*;

@Entity @Table(name = "day41_todos")
public class Day41Todo {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private boolean completed;

    protected Day41Todo() {   
    }

    public Day41Todo(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }
}
