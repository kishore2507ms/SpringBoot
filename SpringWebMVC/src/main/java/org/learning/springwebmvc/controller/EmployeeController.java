package org.learning.springwebmvc.controller;

import org.learning.springwebmvc.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api") // default for all urls
public class EmployeeController {


    // GET MAPPING
    //PathVariable and RequestParam are the dynamic url methods


    @GetMapping("/employees/{employeeId}") //  employees/1
    public EmployeeDTO getEmployeeById1(@PathVariable(name ="employeeId") Long id) {

        return new EmployeeDTO(id,"Kishore","hel@gmail.com",27, LocalDate.of(2027,02,01),true);

    }



    @GetMapping("/employees/{employeeId}") //  employees/1
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId) {

        return new EmployeeDTO(employeeId,"Kishore","hel@gmail.com",27, LocalDate.of(2027,02,01),true);

    }


    /*
            Use the path variable when the parameter is essential part of the url path that identifies a resource
    * */

   @GetMapping("/employees") // employees?age=12
    public String getEmployees(@RequestParam Integer age) {

       return "Hi age"+age;

   }

    @GetMapping("/employees") // employees?age=12&sortBy=age
    public String getEmployees1(@RequestParam (name = "inputAge")Integer age,
                                @RequestParam(required = false) String sortBy) {

        return "Hi age"+age+sortBy;

    }

    /*
     Use the RequestParam parameter when the parameter is optional
     and is used for the filtering , sorting , other modification to the request
    *  */

    //=========================================These are the get mapping methods====================================

    //POST MAPPING

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee) {
        inputEmployee.setId(100L);
        return inputEmployee;
    }

    /*
    @RequestBody is used to bind the http request body to the java object // XML or Json to the java data object

    * */

    //PUT MAPPING

    @PutMapping
    public String updateEmployeeByID() {
        return "Hello from put" ;
    }

    @DeleteMapping
    public String deleteEmployeeByID() {
        return "Hello from delete" ;
    }


}
