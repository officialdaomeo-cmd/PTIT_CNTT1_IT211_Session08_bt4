package com.example.elearning.repository;

import com.example.elearning.entity.CoursePurchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoursePurchaseRepository extends JpaRepository<CoursePurchase, Long> {

    boolean existsByUsernameAndCourseId(String username, Long courseId);
}