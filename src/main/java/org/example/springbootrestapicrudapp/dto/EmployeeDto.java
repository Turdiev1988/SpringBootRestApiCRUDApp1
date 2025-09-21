package org.example.springbootrestapicrudapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


/**
 • Data Transfer Object (DTO) representing an Employee.
 • Used to transfer employee data between the service and controller layers.
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Long departmentId;
}
