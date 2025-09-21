package org.example.springbootrestapicrudapp.service.impl;


import lombok.extern.slf4j.Slf4j;
import org.example.springbootrestapicrudapp.dto.DepartmentDto;
import org.example.springbootrestapicrudapp.entity.Department;
import org.example.springbootrestapicrudapp.exception.ResourceExistsException;
import org.example.springbootrestapicrudapp.exception.ResourceNotFoundException;
import org.example.springbootrestapicrudapp.mapper.DepartmentMapper;
import org.example.springbootrestapicrudapp.repository.DepartmentRepository;
import org.example.springbootrestapicrudapp.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of the {@link DepartmentService} interface.  Provides business logic for
 * managing department resources.
 */

@Slf4j
@Service
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;

    /**
     * Constructs an {@code DepartmentServiceImpl} with the given {@link DepartmentRepository}.
     *
     * @param departmentRepository The repository used to access and persist department data.
     *                           Injected by Spring.
     */

    @Autowired
    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    /**
     * Creates a new department.
     *
     * @param departmentDto The {@link DepartmentDto} object containing the department's data.
     * @return The {@link DepartmentDto} object representing the newly created department.
     * @throws ResourceExistsException if a department already exists with the given name and description.
     */

    @Override
    public DepartmentDto createDepartment(DepartmentDto departmentDto) throws ResourceExistsException {
        if (departmentRepository.existsByDepartmentNameAndDepartmentDescription(
                departmentDto.getDepartmentName(), departmentDto.getDepartmentDescription())){
            log.error("Department already exists with name: {} and description: {}", departmentDto.getDepartmentName(),departmentDto.getDepartmentDescription());
            throw new ResourceExistsException("Ushbu Ishxona malumotlari malumotlar bazasida mavjud!");
        }
        Department department = DepartmentMapper.mapToDepartment(departmentDto);
        Department savedDepartment = departmentRepository.save(department);
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }

    /**
     * Retrieves a department by its ID.
     *
     * @param departmentId The ID of the department to retrieve.
     * @return The {@link DepartmentDto} object representing the department.
     * @throws ResourceNotFoundException if no department is found with the given ID.
     */

    @Override
    public DepartmentDto getDepartmentById(Long departmentId) {
        Department department = getDepartmentIdOrThrow(departmentId);
        log.info("Department with id {} retrieved successfully", department.getId());
        return DepartmentMapper.mapToDepartmentDto(department);
    }

    /**
     * Retrieves a list of all departments.
     *
     * @return A list of {@link DepartmentDto} objects representing all departments.
     */

    @Override
    public List<DepartmentDto> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        List<DepartmentDto> departmentDto = departments.stream().map(DepartmentMapper::mapToDepartmentDto)
                .collect(Collectors.toList());
        log.info("Retrieved {} departments", departmentDto.size());
        return departmentDto;
    }

    /**
     * Updates an existing department.
     *
     * @param departmentId The ID of the department to update.
     * @param updatedDepartment The {@link DepartmentDto} object containing the updated department data.
     * @return The {@link DepartmentDto} object representing the updated department.
     * @throws ResourceNotFoundException if no department is found with the given ID.
     */

    @Override
    public DepartmentDto updateDepartment(Long departmentId, DepartmentDto updatedDepartment) {

        Department department = getDepartmentIdOrThrow(departmentId);

        department.setDepartmentName(updatedDepartment.getDepartmentName());
        department.setDepartmentDescription(updatedDepartment.getDepartmentDescription());

        Department savedDepartment = departmentRepository.save(department);
        log.info("Department with id {} updated successfully", savedDepartment.getId());
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }

    /**
     * Deletes a department by its ID.
     *
     * @param departmentId The ID of the department to delete.
     * @throws ResourceNotFoundException if no department is found with the given ID.
     */

    @Override
    public void deleteDepartment(Long departmentId) {
        Department department = getDepartmentIdOrThrow(departmentId);
        departmentRepository.delete(department);
        log.info("Department with id {} deleted successfully", department.getId());
    }

    /**
     * Utility function to retrieve a department entity or throw an exception if not found.
     *
     * @param departmentId The ID of the department to retrieve.
     * @return The {@link Department} object with the given ID.
     * @throws ResourceNotFoundException if no department is found with the given ID.
     */

    private Department getDepartmentIdOrThrow(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> {
                    log.error("Department with id {} not found", departmentId);
                    return new ResourceNotFoundException("Ishxonaning (ID:"+departmentId+") ma'lumoti ma'lumotlar bazasidan topilmadi");
                });
    }
}