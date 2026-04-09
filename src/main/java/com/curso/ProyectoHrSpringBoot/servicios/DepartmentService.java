package com.curso.ProyectoHrSpringBoot.servicios;
import com.curso.ProyectoHrSpringBoot.dominio.Department;
import com.curso.ProyectoHrSpringBoot.repositorios.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    // Inyección por constructor: garantiza que el servicio tenga su repositorio
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // SECCIÓN CRUD

    @Transactional
    public Department guardar(Department departamento) {
        // Lógica de negocio: Validar que el nombre no sea nulo
        if (departamento.getDepartmentName() == null || departamento.getDepartmentName().isEmpty()) {
            throw new RuntimeException("El nombre del departamento es obligatorio");
        }
        return departmentRepository.save(departamento);
    }

    @Transactional(readOnly = true)
    public List<Department> listarTodos() {
        return departmentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Department> buscarPorId(Long id) {
        return departmentRepository.findById(id);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("No se puede eliminar: Departamento no encontrado");
        }
        departmentRepository.deleteById(id);
    }

    // SECCIÓN DE CONSULTA DE NEGOCIO

    @Transactional(readOnly = true)
    public List<Department> buscarPorNombreContiene(String cadena) {
        System.out.println("LOG: Buscando departamentos que contienen: " + cadena);
        // Utiliza un método derivado del repositorio
        return departmentRepository.findByDepartmentNameContaining(cadena);
    }
}
