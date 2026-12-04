package com.studyplatform.study.service;

import com.studyplatform.study.dto.StudyCreateRequest;
import com.studyplatform.study.dto.StudyUpdateRequest;
import com.studyplatform.study.dto.StudyResponse;
import com.studyplatform.study.entity.Study;
import com.studyplatform.study.repository.StudyRepository;
import com.studyplatform.user.entity.User;
import com.studyplatform.user.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service 
@Transactional(readOnly = true)
public class StudyService {
    private final StudyRepository studyRepository;
    private final UserRepository userRepository; 

    public StudyService(StudyRepository studyRepository, UserRepository userRepository) {
        this.studyRepository = studyRepository;
        this.userRepository = userRepository;
    }

    @Transactional 
    public StudyResponse createStudy(StudyCreateRequest request) {
        User owner = userRepository.findById(request.ownerId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"존재하지 않는 회원입니다."));

        Study study = new Study(owner,request.title(),request.description(),request.capacity());

        Study savedStudy = studyRepository.save(study);

        return StudyResponse.from(savedStudy);
    }

    public List<StudyResponse> getStudies() {
        return studyRepository.findAllWithOwner()
            .stream()
            .map(StudyResponse::from)
            .toList();
    }

    public StudyResponse getStudy(Long id) {
        Study study = findStudy(id);
        return StudyResponse.from(study);
    }

    @Transactional 
    public StudyResponse updateStudy(Long id, StudyUpdateRequest request) {
        Study study = findStudy(id);

        study.update(request.title(),request.description(),request.capacity());

        studyRepository.flush();

        return StudyResponse.from(study);
    }

    @Transactional 
    public void deleteStudy(Long id) {
        Study study = findStudy(id);
        studyRepository.delete(study);
    }

    private Study findStudy(Long id) {
        return studyRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"존재하지 않는 스터디입니다."));
    }
}
