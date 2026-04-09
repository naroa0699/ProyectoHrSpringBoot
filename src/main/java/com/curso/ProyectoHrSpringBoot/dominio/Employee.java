package com.curso.ProyectoHrSpringBoot.dominio;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long id;
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    @Column(nullable = false, unique = true)
    private String email;
    private String phoneNumber;
    @Column(nullable = false)
    private LocalDate hireDate;
    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    @ToString.Exclude // Evita bucle infinito
    @EqualsAndHashCode.Exclude // Evita carga perezosa innecesaria
    private Job job;
    @Column(precision = 8, scale = 2)
    private BigDecimal salary;
    @Column(precision = 2, scale = 2)
    private BigDecimal commissionPct;
    @ManyToOne
    @JoinColumn(name = "manager_id")
    @ToString.Exclude // CRÍTICO: Evita bucle recursivo (Jefe -> Empleado -> Jefe...)
    @EqualsAndHashCode.Exclude
    private Employee manager;
    @ManyToOne
    @JoinColumn(name = "department_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Department department;
}
