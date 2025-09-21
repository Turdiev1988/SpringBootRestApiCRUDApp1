package org.example.springbootrestapicrudapp.mapper;


import org.example.springbootrestapicrudapp.dto.DepartmentDto;
import org.example.springbootrestapicrudapp.entity.Department;

/**
 • Utility class for mapping between {@link Department} entities and {@link DepartmentDto} data transfer objects.
 */
public class DepartmentMapper {

    /**
     * Maps a {@link Department} entity to a {@link DepartmentDto} data transfer object.
     *
     * @param department The {@link Department} entity to map.
     * @return The corresponding {@link DepartmentDto} object.
     */
    public static DepartmentDto mapToDepartmentDto(Department department){
        return new DepartmentDto(
                department.getId(),
                department.getDepartmentName(),
                department.getDepartmentDescription()
        );
    }

    /**
     * Maps a {@link DepartmentDto} data transfer object to a {@link Department} entity.
     *
     * @param departmentDto The {@link DepartmentDto} object to map.
     * @return The corresponding {@link Department} entity.
     */
    public static Department mapToDepartment(DepartmentDto departmentDto){
        return new Department(
                departmentDto.getId(),
                departmentDto.getDepartmentName(),
                departmentDto.getDepartmentDescription()
        );
    }
}
