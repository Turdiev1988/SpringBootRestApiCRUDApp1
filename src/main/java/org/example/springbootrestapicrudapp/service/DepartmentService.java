package org.example.springbootrestapicrudapp.service;

import org.example.springbootrestapicrudapp.dto.DepartmentDto;
import org.example.springbootrestapicrudapp.exception.ResourceExistsException;

import java.util.List;

/**
 * Service interface for managing {@link org.example.springbootrestapicrudapp.entity.Department} resources.
 */
public interface DepartmentService {

    /**
     * Creates a new department.
     *
     * @param departmentDto The {@link DepartmentDto} object containing the department's data.
     * @return The {@link DepartmentDto} object representing the newly created department.
     * @throws ResourceExistsException If a department with the same name and description already exists.
     */
    DepartmentDto createDepartment(DepartmentDto departmentDto) throws ResourceExistsException;

    /**
     * Retrieves a department by its ID.
     *
     * @param departmentId The ID of the department to retrieve.
     * @return The {@link DepartmentDto} object representing the department.
     */
    DepartmentDto getDepartmentById(Long departmentId);

    /**
     * Retrieves a list of all departments.
     *
     * @return A list of {@link DepartmentDto} objects representing all departments.
     */
    List<DepartmentDto> getAllDepartments();

    /**
     * Updates an existing department.
     *
     * @param departmentId The ID of the department to update.
     * @param updatedDepartment The {@link DepartmentDto} object containing the updated department data.
     * @return The {@link DepartmentDto} object representing the updated department.
     */
    DepartmentDto updateDepartment(Long departmentId, DepartmentDto updatedDepartment);

    /**
     * Deletes a department by its ID.
     *
     * @param departmentId The ID of the department to delete.
     */
    void deleteDepartment(Long departmentId);
}

