package org.example.springbootrestapicrudapp.controller;

import org.example.springbootrestapicrudapp.dto.DepartmentDto;
import org.example.springbootrestapicrudapp.exception.ResourceExistsException;
import org.example.springbootrestapicrudapp.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing {@link org.example.springbootrestapicrudapp.entity.Department} resources.
 */

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private DepartmentService departmentService;

    /**
     * Constructs a new {@code DepartmentController} with the given {@link DepartmentService}.
     *
     * @param departmentService The service for managing department data.  Injected by Spring.
     */

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    /**
     * Build Create or Add Department REST API
     * Creates a new department.
     *
     * @param departmentDto The {@link DepartmentDto} object containing the department's data.  Retrieved from the request body.
     * @return ResponseEntity containing the created {@link DepartmentDto} and HTTP status CREATED (201).
     * @throws ResourceExistsException If a department with the same name and description already exists.
     */

    @PostMapping
    public ResponseEntity<DepartmentDto> createDepartment(@RequestBody DepartmentDto departmentDto) throws ResourceExistsException {
        DepartmentDto department = departmentService.createDepartment(departmentDto);
        return new ResponseEntity<>(department, HttpStatus.CREATED);
    }

    /**
     * Build Get Department REST API
     * Retrieves a department by its ID.
     *
     * @param departmentId The ID of the department to retrieve. Retrieved from the URL path.
     * @return ResponseEntity containing the {@link DepartmentDto} and HTTP status OK (200).
     */

    @GetMapping("{id}")
    public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable("id") Long departmentId){
        DepartmentDto departmentDto = departmentService.getDepartmentById(departmentId);
        return ResponseEntity.ok(departmentDto);
    }

    /**
    * Build Get All Departments REST API
     * Retrieves a list of all departments.
    *
     * @return ResponseEntity containing a list of {@link DepartmentDto} objects and HTTP status OK (200).
     */

    @GetMapping
    public ResponseEntity<List<DepartmentDto>> getAllDepartments(){
        List<DepartmentDto> departments = departmentService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }

    /**
     * Build Update Department REST API
     * Updates an existing department.
     *
     * @param departmentId The ID of the department to update. Retrieved from the URL path.
     * @param updatedDepartment The {@link DepartmentDto} object containing the updated department data. Retrieved from the request body.
     * @return ResponseEntity containing the updated {@link DepartmentDto} and HTTP status OK (200).
     */

    @PutMapping("{id}")
    public ResponseEntity<DepartmentDto> updateDepartment(@PathVariable("id") Long departmentId,
                                                          @RequestBody DepartmentDto updatedDepartment){
        DepartmentDto departmentDto = departmentService.updateDepartment(departmentId, updatedDepartment);
        return ResponseEntity.ok(departmentDto);
    }

    /**
     * Build Delete Department REST API
     * Deletes a department by its ID.
     *
     * @param departmentId The ID of the department to delete. Retrieved from the URL path.
     * @return ResponseEntity containing a success message and HTTP status OK (200).
     */

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable("id") Long departmentId){
        departmentService.deleteDepartment(departmentId);
        return ResponseEntity.ok("Ishxona ma'lumoti muvaffaqiyatli o'chirildi!.");
    }

}
