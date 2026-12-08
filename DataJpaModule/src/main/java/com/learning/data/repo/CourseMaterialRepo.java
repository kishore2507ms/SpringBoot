package com.learning.data.repo;

import com.learning.data.entities.CourseMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseMaterialRepo extends JpaRepository<CourseMaterial, Long> {
}
