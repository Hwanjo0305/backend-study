package com.backendstudy.day40;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "day40_users")
public class Day40User {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false)
    private String nickname;

    @OneToMany (mappedBy = "user")
    private List<Day40Todo> todos = new ArrayList<>();

    protected Day40User() {}
    
    public Day40User(String nickname) {
        this.nickname = nickname;
    }

    public Long getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public List<Day40Todo> getTodos() {
        return todos;
    }
}
