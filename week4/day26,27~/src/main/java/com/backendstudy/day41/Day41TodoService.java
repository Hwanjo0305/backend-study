package com.backendstudy.day41;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class Day41TodoService {
    private final Day41TodoRepository repository;

    public Day41TodoService(Day41TodoRepository repository) {
        this.repository = repository;
    }

    public Day41TodoResponse create(String title, boolean completed) {
        Day41Todo todo = new Day41Todo(title, completed);
        return Day41TodoResponse.from(repository.save(todo));
    }

    public List<Day41TodoResponse> findByCompleted(boolean completed) {
        return repository.findByCompleted(completed)
            .stream()
            .map(Day41TodoResponse::from)
            .toList();
    }

    public List<Day41TodoResponse> search(String keyword) {
        return repository.findByTitleContaining(keyword)
            .stream()
            .map(Day41TodoResponse::from)
            .toList();
    }

    public List<Day41TodoResponse> findLatest() {
        return repository.findAllByOrderByIdDesc()
            .stream()
            .map(Day41TodoResponse::from)
            .toList();
    }

    public long count(boolean completed) {
        return repository.countByCompleted(completed);
    }

    public Page<Day41TodoResponse> findPage(boolean completed, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page,size,Sort.by("id").descending());
        return repository.findByCompleted(completed, pageRequest)
            .map(Day41TodoResponse::from);
    }
}
