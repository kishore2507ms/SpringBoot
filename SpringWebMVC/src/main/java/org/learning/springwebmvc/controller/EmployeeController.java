package org.learning.springwebmvc.controller;

import jakarta.validation.Valid;
import org.learning.springwebmvc.dto.EmployeeDTO;
import org.learning.springwebmvc.entities.EmployeeEntity;
import org.learning.springwebmvc.exceptions.ResourceNotFoundException;
import org.learning.springwebmvc.repositories.EmployeeRepo;
import org.learning.springwebmvc.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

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

        @ExceptionHandler(NoSuchElementException.class)
        public String HandleEmployeeFound(NoSuchElementException exception){
            return "Employee not found";

        }
//        @GetMapping("/employees/{employeeId}") //  employees/1
//        public EmployeeDTO getEmployeeById(@PathVariable Long employeeId) {
//            return employeeService.getEmployeeById(employeeId);
//        }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeById(id);
        return employeeDTO
                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: "+id));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(@RequestParam(required = false, name = "inputAge") Integer age,
                                                             @RequestParam(required = false) String sortBy) {
        return ResponseEntity.ok(employeeService.getEmployees());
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
//        @GetMapping("/employees") // employees?inputAge=12&sortBy=age
//        public List<EmployeeDTO> getEmployees(@RequestParam(name = "inputAge", required = false) Integer age,
//                                 @RequestParam(required = false) String sortBy) {
//            return employeeService.getEmployees();
//
//        }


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
    public ResponseEntity<EmployeeDTO> createNewEmployee(@RequestBody @Valid EmployeeDTO inputEmployee) {
        EmployeeDTO savedEmployee = employeeService.createNewEmployee(inputEmployee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    /*
    @RequestBody is used to bind the http request body to the java object // XML or Json to the java data object

    * */

    //PUT MAPPING

    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO employeeDTO, @PathVariable Long employeeId) {
        return ResponseEntity.ok(employeeService.updateEmployeeById(employeeId, employeeDTO));
    }


    //DELETE MAPPING

    @DeleteMapping(path = "/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable Long employeeId) {
        boolean gotDeleted = employeeService.deleteEmployeeById(employeeId);
        if (gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

    //PATCH MAPPING

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@RequestBody Map<String, Object> updates,
                                                                 @PathVariable Long employeeId) {
        EmployeeDTO employeeDTO = employeeService.updatePartialEmployeeById(employeeId, updates);
        if (employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);
    }


}
