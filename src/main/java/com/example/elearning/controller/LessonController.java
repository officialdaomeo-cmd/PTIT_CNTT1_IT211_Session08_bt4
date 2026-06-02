package com.example.elearning.controller;

import com.example.elearning.dto.LessonVideoResponse;
import com.example.elearning.service.LessonService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/watch")
    public ResponseEntity<LessonVideoResponse> watchLesson(
            @RequestHeader("X-User")
            @NotBlank(message = "X-User không được để trống")
            String username,

            @RequestParam("lessonId")
            @Min(value = 1, message = "lessonId phải lớn hơn hoặc bằng 1")
            Long lessonId
    ) {
        LessonVideoResponse response = lessonService.watchLesson(lessonId, username);
        return ResponseEntity.ok(response);
    }
}