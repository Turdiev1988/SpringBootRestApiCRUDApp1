package org.example.springbootrestapicrudapp.mapper;

import org.example.springbootrestapicrudapp.dto.EmployeeDto;
import org.example.springbootrestapicrudapp.entity.Employee;

/**
 • Utility class for mapping between {@link Employee} entities and {@link EmployeeDto} data transfer objects.
 */
public class EmployeeMapper {

    /**
     * Maps an {@link Employee} entity to an {@link EmployeeDto} data transfer object.
     *
     * @param employee The {@link Employee} entity to map.
     * @return The corresponding {@link EmployeeDto} object.
     */
    public static EmployeeDto mapToEmployeeDto(Employee employee){
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getDepartment().getId()
        );
    }

    /**
     * Maps an {@link EmployeeDto} data transfer object to an {@link Employee} entity.
     *
     * @param employeeDto The {@link EmployeeDto} object to map.
     * @return The corresponding {@link Employee} entity.
     */
    public static Employee mapToEmployee(EmployeeDto employeeDto){
        Employee employee = new Employee();
        employee.setId(employeeDto.getId());
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());
        return employee;
    }
}
