package com.backendstudy.day42;

import com.backendstudy.day34.TodoNotFoundException;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional (readOnly = true)
public class Day42TodoService {
    private final Day42TodoRepository todoRepository;

    public Day42TodoService(Day42TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Day42Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    @Transactional 
    public Day42Todo createTodo(String title) {
        Day42Todo todo = new Day42Todo(title, false);
        return todoRepository.save(todo);
    }

    public Day42Todo getTodo(Long id) {
        return todoRepository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Transactional 
    public Day42Todo updateTodo(Long id, String title, boolean completed) {
        Day42Todo todo = getTodo(id);

        todo.setTitle(title);
        todo.setCompleted(completed);

        return todo;
    }

    @Transactional 
    public void deleteTodo(Long id) {
        Day42Todo todo = getTodo(id);
        todoRepository.delete(todo);
    }
    
}
