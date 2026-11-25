package com.backendstudy.day41;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;


@RestController
@RequestMapping ("/day41/todos")
public class Day41TodoController {
    private final Day41TodoService service;

    public Day41TodoController(Day41TodoService service) {
        this.service = service;
    }

    @PostMapping 
    @ResponseStatus (HttpStatus.CREATED)
    public Day41TodoResponse create(@RequestBody CreateRequest request) {
        return service.create(request.title(), request.completed());
    }

    @GetMapping("/filter")
    public List<Day41TodoResponse> filter(@RequestParam("completed") boolean completed) {
        return service.findByCompleted(completed);
    }

    @GetMapping("/search")
    public List<Day41TodoResponse> search(@RequestParam("keyword") String keyword) {
        return service.search(keyword);
    }

    @GetMapping("/latest")
    public List<Day41TodoResponse> latest() {
        return service.findLatest();
    }

    @GetMapping("/count")
    public long count(@RequestParam("completed") boolean completed) {
        return service.count(completed);
    }
 
    @GetMapping("/page")
    public Page<Day41TodoResponse> page(
            @RequestParam(name="completed", defaultValue = "false") boolean completed,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {
        return service.findPage(completed,page, size);
    }

    public record CreateRequest(String title, boolean completed) {
    }
}
