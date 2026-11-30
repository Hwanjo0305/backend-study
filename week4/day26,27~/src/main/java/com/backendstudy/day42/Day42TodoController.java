package com.backendstudy.day42;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController 
@RequestMapping ("day42/todos")
public class Day42TodoController {
    private final Day42TodoService todoService;
    
    public Day42TodoController(Day42TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<Day42TodoResponse> getTodos() {
        return todoService.getAllTodos()
                .stream()
                .map(Day42TodoResponse::from)
                .toList();
    }

    @GetMapping ("/{id}")
    public Day42TodoResponse getTodo(@PathVariable Long id) {
        Day42Todo todo = todoService.getTodo(id);
        return Day42TodoResponse.from(todo);
    }

    @PutMapping("/{id}")
    public Day42TodoResponse updateTodo(
        @PathVariable Long id, 
        @Valid @RequestBody Day42UpdateTodoRequest request
    ) {
        Day42Todo todo = todoService.updateTodo(
            id,
            request.title(),
            request.completed()
        );
        return Day42TodoResponse.from(todo);
    }

    @DeleteMapping ("/{id}")
    @ResponseStatus (HttpStatus.NO_CONTENT)
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    }

    @PostMapping 
    @ResponseStatus (HttpStatus.CREATED)
    public Day42TodoResponse createTodo(
        @Valid @RequestBody Day42CreateTodoRequest request
    ) {
        Day42Todo todo = todoService.createTodo(request.title());
        return Day42TodoResponse.from(todo);
    }
    
}
