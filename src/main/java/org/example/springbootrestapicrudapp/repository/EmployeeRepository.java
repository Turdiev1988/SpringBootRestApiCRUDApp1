package org.example.springbootrestapicrudapp.repository;

import org.example.springbootrestapicrudapp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing {@link Employee} entities in the database.
 * Extends {@link JpaRepository} to provide standard CRUD operations and pagination.
 */

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Checks if an employee exists with the given first name and last name (case-insensitive).
     *
     * @param firstName The first name of the employee to check for.
     * @param lastName  The last name of the employee to check for.
     * @return {@code true} if an employee exists with the given first name and last name, {@code false} otherwise.
     */
    @Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
            "FROM Employee e " +
            "WHERE LOWER(e.firstName) = LOWER(:firstName) " +
            "AND LOWER(e.lastName) = LOWER(:lastName)")
    boolean existsByFirstNameAndLastName(@Param("firstName") String firstName, @Param("lastName") String lastName);
}

