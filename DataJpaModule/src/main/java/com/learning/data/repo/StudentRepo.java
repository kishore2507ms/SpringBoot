package com.learning.data.repo;

import com.learning.data.entities.Student;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface StudentRepo extends JpaRepository<Student, Long> {

    public Student findByFirstName(String firstName);

    public Student findByFirstNameAndLastName(String firstName, String lastName);

    @Query("SELECT s FROM Student s WHERE s.emailId = ?1") // ?1 is the meaning of the first parameter
    Student getStudentByEmailAddress(String email);

    @Query("SELECT s.firstName FROM Student s WHERE s.emailId = ?1") // ?1 is the meaning of the first parameter
    Student getStudentFirstNameByEmailAddress(String email);


    @Modifying
    @Transactional
    @Query(
            value = "UPDATE Student s SET s.first_name = ?1 WHERE s.email_id = ?2",
            nativeQuery = true
    )
    int updateStudentNameByEmailId(String firstName,String email);


}
