package com.backendstudy.day41;

public record Day41TodoResponse(Long id, String title, boolean completed) {
    public static Day41TodoResponse from(Day41Todo todo) {
        return new Day41TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.isCompleted()
        );
    }
}
