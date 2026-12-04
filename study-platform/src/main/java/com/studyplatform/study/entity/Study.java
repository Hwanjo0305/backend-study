package com.studyplatform.study.entity;

import com.studyplatform.user.entity.User;
import jakarta.persistence.*;
import java.time.Instant;

@Entity 
@Table(name = "studies")
public class Study {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;
    
    @Column(nullable = false, length = 100)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description; 

    @Column(nullable = false)
    private int capacity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Study() {

    }
    public Study(User owner, String title, String description, int capacity) {
        this.owner = owner;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
    }

    @PrePersist 
    private void prePersist() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate 
    private void preUpdate() {
        this.updatedAt = Instant.now();
    }

    public void update(String title, String description, int capacity) {
        this.title = title;
        this.description = description;
        this.capacity = capacity;
    }

    public Long getId() {
        return id;
    }

    public User getOwner(){
        return owner;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getCapacity() {
        return capacity;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
