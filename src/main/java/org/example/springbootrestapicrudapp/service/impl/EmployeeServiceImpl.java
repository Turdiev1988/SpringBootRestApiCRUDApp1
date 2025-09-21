package org.example.springbootrestapicrudapp.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.springbootrestapicrudapp.dto.EmployeeDto;
import org.example.springbootrestapicrudapp.entity.Department;
import org.example.springbootrestapicrudapp.entity.Employee;
import org.example.springbootrestapicrudapp.exception.ResourceExistsException;
import org.example.springbootrestapicrudapp.exception.ResourceNotFoundException;
import org.example.springbootrestapicrudapp.mapper.EmployeeMapper;
import org.example.springbootrestapicrudapp.repository.DepartmentRepository;
import org.example.springbootrestapicrudapp.repository.EmployeeRepository;
import org.example.springbootrestapicrudapp.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of the {@link EmployeeService} interface. Provides the business logic
 * for managing employee resources, including creating, retrieving, updating, and deleting employees.
 */

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    private DepartmentRepository departmentRepository;

    /**
     * Constructs an {@code EmployeeServiceImpl} with the given {@link EmployeeRepository} and {@link DepartmentRepository}.
     *
     * @param employeeRepository The repository used to access and persist employee data.
     * @param departmentRepository The repository used to access and persist department data.
     *                           Both are injected by Spring.
     */

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    /**
     * Creates a new employee.
     *
     * @param employeeDto The {@link EmployeeDto} object containing the employee's data.
     * @return The {@link EmployeeDto} object representing the newly created employee.
     * @throws ResourceNotFoundException if the department associated with the employee is not found.
     * @throws ResourceExistsException if an employee already exists with the given first name and last name.
     */

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) throws ResourceNotFoundException, ResourceExistsException {
        if (employeeRepository.existsByFirstNameAndLastName(
                employeeDto.getFirstName(), employeeDto.getLastName())){
            log.error("Employee already exists with name: {} {}", employeeDto.getFirstName(), employeeDto.getLastName());
            throw new ResourceExistsException("Ushbu hodimning malumotlari malumotlar bazasida mavjud!");
        }
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        // Retrieve the department or throw an exception
        Department department = getDepartmentIdOrThrow(employeeDto.getDepartmentId());

        employee.setDepartment(department);
        log.info("Department with id {} found for employee", department.getId()); // Log successful retrieval

        Employee savedEmployee = employeeRepository.save(employee);
        log.info("Employee with id {} created successfully", savedEmployee.getId()); // Log successful creation
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    /**
     * Retrieves an employee by their ID.
     *
     * @param employeeId The ID of the employee to retrieve.
     * @return The {@link EmployeeDto} object representing the employee.
     * @throws ResourceNotFoundException if no employee is found with the given ID.
     */

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = getEmployeeIdOrThrow(employeeId);
        log.info("Employee with id {} retrieved successfully", employee.getId());
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    /**
     * Retrieves a list of all employees.
     *
     * @return A list of {@link EmployeeDto} objects representing all employees.
     */
    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeDto> employeeDto = employees.stream().map(EmployeeMapper::mapToEmployeeDto)
                .collect(Collectors.toList());
        log.info("Retrieved {} employees", employeeDto.size());
        return employeeDto;
    }

    /**
     * Updates an existing employee.
     *
     * @param employeeId The ID of the employee to update.
     * @param updatedEmployee The {@link EmployeeDto} object containing the updated employee data.
     * @return The {@link EmployeeDto} object representing the updated employee.
     * @throws ResourceNotFoundException if no employee is found with the given ID, or if the new department is not found.
     */

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {

        Employee employee = getEmployeeIdOrThrow(employeeId);
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());

        Department department = getDepartmentIdOrThrow(updatedEmployee.getDepartmentId());

        employee.setDepartment(department);
        log.info("Department with id {} updated for employee", department.getId());
        Employee updatedEmployeeObj = employeeRepository.save(employee);
        log.info("Employee with id {} updated successfully", updatedEmployeeObj.getId());
        return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);
    }

    /**
     * Deletes an employee by their ID.
     *
     * @param employeeId The ID of the employee to delete.
     * @throws ResourceNotFoundException if no employee is found with the given ID.
     */

    @Override
    public void deleteEmployee(Long employeeId) {

        Employee employee = getEmployeeIdOrThrow(employeeId);

        employeeRepository.delete(employee);
        log.info("Employee with id {} deleted successfully", employee.getId());
    }

    /**
     * Utility function to retrieve entity or throw exception if not found.
     *
     * @param employeeId The ID of the employee to retrieve.
     * @return The {@link Employee} object with the given ID.
     * @throws ResourceNotFoundException if no employee is found with the given ID.
     */

    private Employee getEmployeeIdOrThrow(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> {
                    log.error("Employee with id {} not found", employeeId);
                    return new ResourceNotFoundException("Xodimning (ID:"+employeeId+") ma'lumoti ma'lumotlar bazasidan topilmadi");
                });
    }

    /**
     * Utility function to retrieve a department or throw an exception if not found.
     *
     * @param departmentId The ID of the department to retrieve.
     * @return The {@link Department} object with the given ID.
     * @throws ResourceNotFoundException if no department is found with the given ID.
     */

    private Department getDepartmentIdOrThrow(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(()-> {
                    log.error("Department with id {} not found", departmentId);
                    return new ResourceNotFoundException("Ishxona ma'lumoti(ID:" + departmentId+") ma'lumotlar bazasidan topilmadi!");
                });
    }
}

