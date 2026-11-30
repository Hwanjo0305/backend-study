package com.backendstudy.day42;

public record Day42TodoResponse(
    Long id,
    String title,
    boolean completed
) {
    public static Day42TodoResponse from(Day42Todo todo) {
        return new Day42TodoResponse(
            todo.getId(),
            todo.getTitle(),
            todo.isCompleted());
    }
}
