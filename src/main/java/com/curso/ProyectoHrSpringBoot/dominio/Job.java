package com.curso.ProyectoHrSpringBoot.dominio;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {

    @Id
    @Column(name = "job_id", length = 10)
    private String id; // Ejemplo: 'IT_PROG'

    @Column(name = "job_title", nullable = false, length = 35)
    private String jobTitle;

    private Double minSalary;
    private Double maxSalary;
}
