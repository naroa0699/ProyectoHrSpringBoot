package com.curso.ProyectoHrSpringBoot.repositorios;

import com.curso.ProyectoHrSpringBoot.dominio.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Interfaz de Repositorio para la entidad Department.
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // CONSULTAS DERIVADAS (Query Methods)

    /**
     * Busca departamentos por nombre exacto.
     */
    List<Department> findByDepartmentName(String name);

    /**
     * Busca departamentos cuyo nombre contenga una cadena (útil para buscadores).
     * Este es el método que utilizamos en el DepartmentService anterior.
     */
    List<Department> findByDepartmentNameContaining(String partialName);

    /**
     * Busca departamentos asociados a una ubicación específica (Location ID).
     * Basado en la relación de la tabla 'departments' con 'locations'
     */
    List<Department> findByLocationId(Long locationId);
}