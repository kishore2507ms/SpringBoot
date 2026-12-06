package com.learning.data;


import com.learning.data.entities.Guardian;
import com.learning.data.entities.Student;
import com.learning.data.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@DataJpaTest
public class StudentRepoTest {
    @Autowired
    private StudentRepo studentRepo;

    public void saveStudent(){
        Student student = Student.builder()
                .firstName("John")
                .emailId("john@gmail.com")
                .lastName("Doe")
//                .GuardianName("Jeeva")
//                .GuardianEmail("jeeva@gmail.com")
//                .GuardianMobile("9876543210")
                .build();
        studentRepo.save(student);
    }

    public void saveStudentWithGuardian(){

        Guardian guardian = Guardian.builder()
                .name("Jeeva")
                .email("jeeva@gmail.com")
                .mobile("9876543210")
                .build();
        Student student = Student.builder()
                .firstName("John")
                .emailId("john@gmail.com")
                .lastName("Doe")
                .guardian(guardian)
                .build();
    }

    public void  findStudentByFirstName(){
        Student student = studentRepo.findByFirstName("John");
        System.out.println("The student is:" + student);
    }

    public void findStudentByFirstNameAndLastName(){
        Student student = studentRepo.findByFirstNameAndLastName("John", "Doe");
        System.out.println("The student is:" + student);
    }



    public void getAllStudents(){
        List<Student> students = studentRepo.findAll();
        System.out.println("The students are:" + students);

    }


}
