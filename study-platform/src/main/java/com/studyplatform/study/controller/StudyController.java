package com.studyplatform.study.controller;

import com.studyplatform.study.dto.StudyCreateRequest;
import com.studyplatform.study.dto.StudyUpdateRequest;
import com.studyplatform.study.dto.StudyResponse;
import com.studyplatform.study.service.StudyService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController 
@RequestMapping ("/api/studies")
public class StudyController {
    private final StudyService studyService;
    
    public StudyController(StudyService studyService) {
        this.studyService = studyService;
    }

    @PostMapping 
    public ResponseEntity<StudyResponse> createStudy(@Valid @RequestBody StudyCreateRequest request) {
        StudyResponse response = studyService.createStudy(request);
        URI location = URI.create("/api/studies/" + response.id());
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping 
    public ResponseEntity<List<StudyResponse>> getStudies() {
        return ResponseEntity.ok(studyService.getStudies());
    }

    @GetMapping ("/{id}")
    public ResponseEntity<StudyResponse> getStudy(@PathVariable("id") Long id) {
        return ResponseEntity.ok(studyService.getStudy(id));
    }

    @PutMapping ("/{id}")
    public ResponseEntity<StudyResponse> updateStudy(@PathVariable("id") Long id, @Valid @RequestBody StudyUpdateRequest request) {
        return ResponseEntity.ok(studyService.updateStudy(id, request));
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteStudy(@PathVariable("id") Long id) {
        studyService.deleteStudy(id);
        return ResponseEntity.noContent().build();
    }
}
