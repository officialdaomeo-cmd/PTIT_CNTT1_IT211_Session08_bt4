package com.example.elearning.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course_purchases")
public class CoursePurchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private Long courseId;

    public CoursePurchase() {
    }

    public CoursePurchase(Long id, String username, Long courseId) {
        this.id = id;
        this.username = username;
        this.courseId = courseId;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}