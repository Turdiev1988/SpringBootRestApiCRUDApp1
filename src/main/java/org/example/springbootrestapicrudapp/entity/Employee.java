package org.example.springbootrestapicrudapp.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 • Represents an Employee entity, persisted to the database.
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Ism", nullable = false)
    private String firstName;

    @Column(name = "Familiya", nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
}
