package com.learning.data.repo;

import com.learning.data.entities.Course;
import org.springframework.data.domain.SearchResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course, Long> {
    SearchResult<Object> findByTitleContaining(String title);
}
