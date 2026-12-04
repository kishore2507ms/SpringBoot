package org.learning.springwebmvc.controller;

import jakarta.validation.Valid;
import org.learning.springwebmvc.dto.EmployeeDTO;
import org.learning.springwebmvc.entities.EmployeeEntity;
import org.learning.springwebmvc.repositories.EmployeeRepo;
import org.learning.springwebmvc.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api") // default for all urls
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    // GET MAPPING
    //PathVariable and RequestParam are the dynamic url methods


//    @GetMapping("/employees/{employeeId}") //  employees/1
//    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId) {
//
//        return new EmployeeDTO(employeeId,"Kishore","hel@gmail.com",27, LocalDate.of(2027,02,01),true);
//
//    }
        @GetMapping("/employees/{employeeId}") //  employees/1
        public EmployeeDTO getEmployeeById(@PathVariable Long employeeId) {
            return employeeService.getEmployeeById(employeeId);
        }




    /*
            Use the path variable when the parameter is essential part of the url path that identifies a resource
    * */

//    @GetMapping("/employees") // employees?inputAge=12&sortBy=age
//    public String getEmployees(@RequestParam(name = "inputAge", required = false) Integer age,
//                               @RequestParam(required = false) String sortBy) {
//        return "Hi age" + age + sortBy;
//
//    }
        @GetMapping("/employees") // employees?inputAge=12&sortBy=age
        public List<EmployeeDTO> getEmployees(@RequestParam(name = "inputAge", required = false) Integer age,
                                 @RequestParam(required = false) String sortBy) {
            return employeeService.getEmployees();

        }


    /*
     Use the RequestParam parameter when the parameter is optional
     and is used for the filtering , sorting , other modification to the request
    *  */

    //=========================================These are the get mapping methods====================================

    //POST MAPPING

//    @PostMapping
//    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee) {
//        inputEmployee.setId(100L);
//        return inputEmployee;
//    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody @Valid  EmployeeDTO inputEmployee) {
        return employeeService.createNewEmployee(inputEmployee);
    }

    /*
    @RequestBody is used to bind the http request body to the java object // XML or Json to the java data object

    * */

    //PUT MAPPING

    @PutMapping("/{employeeId}")
    public EmployeeDTO updateEmployeeByID(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId) {
        return employeeService.updateEmployeeById(employeeId,employeeDTO) ;
    }

    //DELETE MAPPING
    @DeleteMapping("/{employeeId}")
    public boolean deleteEmployeeByID(@PathVariable Long employeeId) {

        return employeeService.deleteEmployeeById(employeeId);
    }


}
