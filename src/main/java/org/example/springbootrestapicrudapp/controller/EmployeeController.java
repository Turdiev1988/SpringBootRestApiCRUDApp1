package org.example.springbootrestapicrudapp.controller;

import org.example.springbootrestapicrudapp.dto.EmployeeDto;
import org.example.springbootrestapicrudapp.exception.ResourceExistsException;
import org.example.springbootrestapicrudapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing employee resources.
 */
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Constructs a new EmployeeController with the given EmployeeService.
     *
     * @param employeeService The EmployeeService to use for managing employees.  Injected by Spring.
     */
    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     *  Build Add Employee REST API
     * Creates a new employee.
     *
     * @param employeeDto The EmployeeDto object containing the employee's data.  Passed in the request body.
     * @return ResponseEntity containing the saved EmployeeDto and HTTP status CREATED (201).
     */
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) throws ResourceExistsException {
        EmployeeDto savedEmployeeDto = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployeeDto, HttpStatus.CREATED);
    }

    /**
     * Build Get Employee REST API
     * Retrieves an employee by their ID.
     *
     * @param id The ID of the employee to retrieve.  Taken from the URL path.
     * @return ResponseEntity containing the EmployeeDto and HTTP status OK (200), or potentially NOT_FOUND (404) if the employee is not found.
     */
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployee(@PathVariable Long id){
        EmployeeDto employeeDto = employeeService.getEmployeeById(id);
        return new ResponseEntity<>(employeeDto, HttpStatus.OK);
    }

    /**
     * Build Get All Employees REST API
     * Retrieves a list of all employees.
     *
     * @return ResponseEntity containing a List of EmployeeDto objects and HTTP status OK (200).
     */
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> employees = employeeService.getAllEmployees();
        return new ResponseEntity<>(employees,HttpStatus.OK);
    }

    /**
     * Build Update Employee REST API
     * Updates an existing employee.
     *
     * @param id The ID of the employee to update.  Taken from the URL path.
     * @param employeeDto The EmployeeDto object containing the updated employee data.  Passed in the request body.
     * @return ResponseEntity containing the updated EmployeeDto and HTTP status OK (200), or potentially NOT_FOUND (404) if the employee is not found.
     */
    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long id, @RequestBody EmployeeDto employeeDto) {
        EmployeeDto updatedEmployeeDto = employeeService.updateEmployee(id, employeeDto);
        return new ResponseEntity<>(updatedEmployeeDto, HttpStatus.OK);
    }

    /**
     * Build Delete Employee REST API
     * Deletes an employee by their ID.
     *
     * @param id The ID of the employee to delete. Taken from the URL path.
     * @return ResponseEntity containing a success message and HTTP status OK (200).
     */
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id){
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>("Ishchining ma'lumoti muvaffaqiyatli o'chirildi!", HttpStatus.OK);
    }
}
