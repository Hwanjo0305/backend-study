package com.studyplatform.study.repository;

import com.studyplatform.study.entity.Study;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudyRepository extends JpaRepository<Study, Long> {
    
    @Query("SELECT s FROM Study s JOIN FETCH s.owner")
    List<Study> findAllWithOwner();
}
