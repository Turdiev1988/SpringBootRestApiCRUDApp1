package org.example.springbootrestapicrudapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 • Data Transfer Object (DTO) representing an Department.
 • Used to transfer department data between the service and controller layers.
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {
    private Long id;
    private String departmentName;
    private String departmentDescription;
}