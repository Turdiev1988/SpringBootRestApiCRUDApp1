package org.example.springbootrestapicrudapp.service;

import org.example.springbootrestapicrudapp.dto.EmployeeDto;
import org.example.springbootrestapicrudapp.exception.ResourceExistsException;

import java.util.List;

public interface EmployeeService {

    /**
     * Creates a new employee.
     *
     * @param employeeDto The EmployeeDto object containing the employee's data.
     * @return The EmployeeDto object representing the newly created employee.
     */
    EmployeeDto createEmployee(EmployeeDto employeeDto) throws ResourceExistsException;

    /**
     * Retrieves an employee by their ID.
     *
     * @param employeeId The ID of the employee to retrieve.
     * @return The EmployeeDto object representing the employee, or null if not found.
     */
    EmployeeDto getEmployeeById(Long employeeId);

    /**
     * Retrieves a list of all employees.
     *
     * @return A List of EmployeeDto objects representing all employees.
     */
    List<EmployeeDto> getAllEmployees();

    /**
     * Updates an existing employee.
     *
     * @param employeeId The ID of the employee to update.
     * @param employeeDto The EmployeeDto object containing the updated employee data.
     * @return The EmployeeDto object representing the updated employee.
     */
    EmployeeDto updateEmployee(Long employeeId , EmployeeDto employeeDto);

    /**
     * Deletes an employee by their ID.
     *
     * @param employeeId The ID of the employee to delete.
     */
    void deleteEmployee(Long employeeId);
}

