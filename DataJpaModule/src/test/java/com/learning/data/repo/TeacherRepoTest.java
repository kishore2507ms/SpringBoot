package com.dailycodebuffer.spring.data.jpa.tutorial.repository;

import com.learning.data.entities.Course;
import com.learning.data.entities.Teacher;
import com.learning.data.repo.TeacherRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TeacherRepoTest {

    @Autowired
    private TeacherRepo teacherRepository;

    @Test
    public void saveTeacher() {

        Course courseDBA = Course.builder()
                .title("DBA")
                .credits(5)
                .build();

        Course courseJava = Course.builder()
                .title("Java")
                .credits(6)
                .build();

        Teacher teacher =
                Teacher.builder()
                        .firstName("Qutub")
                        .lastName("Khan")
                        //.courses(List.of(courseDBA,courseJava))
                        .build();

        teacherRepository.save(teacher);
    }
}