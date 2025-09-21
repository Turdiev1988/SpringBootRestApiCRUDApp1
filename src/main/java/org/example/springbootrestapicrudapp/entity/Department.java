package org.example.springbootrestapicrudapp.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 • Represents an Department entity, persisted to the database.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Ishxonalar")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Ishxona_nomi")
    private String departmentName;

    @Column(name = "Ishxona_tavsifi")
    private String departmentDescription;
}