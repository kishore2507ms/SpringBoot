package com.learning.data.repo;

import com.learning.data.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {

    public Student findByFirstName(String firstName);

    public Student findByFirstNameAndLastName(String firstName, String lastName);
}
