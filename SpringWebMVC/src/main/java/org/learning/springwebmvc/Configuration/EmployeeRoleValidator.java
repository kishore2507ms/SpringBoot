package org.learning.springwebmvc.Configuration;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidationAnnotation,String>implements  {

    @Override
    public boolean isValid(String inputRole, ConstraintValidatorContext context) {
        List<String> role = List.of("USER", "ADMIN");
        return role.contains(inputRole);
    }
}
