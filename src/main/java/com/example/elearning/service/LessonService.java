package com.example.elearning.service;

import com.example.elearning.dto.LessonVideoResponse;
import com.example.elearning.entity.LessonVideo;
import com.example.elearning.exception.AccessDeniedException;
import com.example.elearning.exception.ResourceNotFoundException;
import com.example.elearning.repository.CoursePurchaseRepository;
import com.example.elearning.repository.LessonVideoRepository;
import org.springframework.stereotype.Service;

@Service
public class LessonService {

    private final LessonVideoRepository lessonVideoRepository;
    private final CoursePurchaseRepository coursePurchaseRepository;

    public LessonService(
            LessonVideoRepository lessonVideoRepository,
            CoursePurchaseRepository coursePurchaseRepository
    ) {
        this.lessonVideoRepository = lessonVideoRepository;
        this.coursePurchaseRepository = coursePurchaseRepository;
    }

    public LessonVideoResponse watchLesson(Long lessonId, String username) {
        LessonVideo lessonVideo = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Lesson video not found with id = " + lessonId
                ));

        boolean freeVideo = Boolean.TRUE.equals(lessonVideo.getIsFree());

        boolean purchased = coursePurchaseRepository.existsByUsernameAndCourseId(
                username,
                lessonVideo.getCourseId()
        );

        if (!freeVideo && !purchased) {
            throw new AccessDeniedException("You have not purchased this course yet.");
        }

        return new LessonVideoResponse(
                lessonVideo.getId(),
                lessonVideo.getCourseId(),
                lessonVideo.getVideoUrl(),
                lessonVideo.getIsFree()
        );
    }
}