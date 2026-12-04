package com.studyplatform.study.dto;

import com.studyplatform.study.entity.Study;
import java.time.Instant;

public record StudyResponse(
    Long id,
    Long ownerId,
    String ownerNickname,
    String title,
    String description,
    int capacity,
    Instant createdAt,
    Instant updatedAt
) {
    
    public static StudyResponse from(Study study) {
        return new StudyResponse(
            study.getId(),
            study.getOwner().getId(),
            study.getOwner().getNickname(),
            study.getTitle(),
            study.getDescription(),
            study.getCapacity(),
            study.getCreatedAt(),
            study.getUpdatedAt());
    }
}
