package com.example.elearning.dto;

public class LessonVideoResponse {

    private Long lessonId;
    private Long courseId;
    private String videoUrl;
    private Boolean isFree;

    public LessonVideoResponse() {
    }

    public LessonVideoResponse(Long lessonId, Long courseId, String videoUrl, Boolean isFree) {
        this.lessonId = lessonId;
        this.courseId = courseId;
        this.videoUrl = videoUrl;
        this.isFree = isFree;
    }

    public Long getLessonId() {
        return lessonId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public Boolean getIsFree() {
        return isFree;
    }
}