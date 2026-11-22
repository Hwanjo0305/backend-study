package com.backendstudy.day40;

import jakarta.persistence.*;

@Entity
@Table(name = "day40_todos")
public class Day40Todo {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Day40User user;

    protected Day40Todo() {}

    public Day40Todo(String title, Day40User user) {
        this.title = title;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Day40User getUser() {
        return user;
    }
}
