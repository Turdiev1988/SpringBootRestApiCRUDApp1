package org.example.springbootrestapicrudapp.repository;

import org.example.springbootrestapicrudapp.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Repository interface for managing {@link Department} entities in the database.
 * Extends {@link JpaRepository} to provide standard CRUD operations and pagination.
 */
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /**
     * Checks if a department exists with the given name and description (case-insensitive).
     *
     * @param departmentName The name of the department to check for.
     * @param departmentDescription The description of the department to check for.
     * @return {@code true} if a department exists with the given name and description, {@code false} otherwise.
     */
    @Query("SELECT CASE WHEN COUNT(d) > 0 THEN true ELSE false END " +
            "FROM Department d " +
            "WHERE LOWER(d.departmentName) = LOWER(:departmentName) " +
            "AND LOWER(d.departmentDescription) = LOWER(:departmentDescription)")
    boolean existsByDepartmentNameAndDepartmentDescription(@Param("departmentName") String departmentName, @Param("departmentDescription") String departmentDescription);
}

