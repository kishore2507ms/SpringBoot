package org.learning.springwebmvc.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import org.learning.springwebmvc.Configuration.EmployeeRoleValidationAnnotation;

import java.time.LocalDate;


public class EmployeeDTO {


    private Long id;
    @NotBlank(message = "The name is required")
    @Size(min = 3, max = 30, message = "The name should be between the characters of 3 and 30")
    private String name;

    @Email(message = "Email should be the valid email")
    private String email;

    @Max(value = 60, message = "Age of the employee cannot exceed age of 60")
    @Min(value = 18, message = "Age of the employee must be above age of 18")
    private Integer age;
    private LocalDate dateOfJoining;

    @AssertTrue(message = "The employee should be active")
    @JsonProperty("isActive")
    private Boolean isActive;

    @NotBlank(message = "The role of the user cannot be blank")
    //@Pattern(regexp = "^(ADMIN|USER)$",message = "The Role of the user can either be ADMIN or USER")
    @EmployeeRoleValidationAnnotation
    private String role;

    @NotNull
    @Positive(message = "The salary must be positive")
    private Integer salary;

    public EmployeeDTO() {
    }

    public EmployeeDTO(Long id, String name, String email, Integer age, LocalDate dateOfJoining, Boolean isActive, String role, Integer salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.dateOfJoining = dateOfJoining;
        this.isActive = isActive;
        this.role = role;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

}
