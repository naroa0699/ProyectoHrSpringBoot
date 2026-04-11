package com.curso.ProyectoHrSpringBoot.Util;
import com.curso.ProyectoHrSpringBoot.dominio.Department;
import com.curso.ProyectoHrSpringBoot.servicios.DepartmentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

//Component
public class DepartmentRunner implements CommandLineRunner {

    private final DepartmentService departmentService;

    public DepartmentRunner(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n--- INICIO PRUEBAS SERVICIO DE DEPARTAMENTOS ---");

        // 1. CREATE
        Department nuevoDept = new Department();
        nuevoDept.setDepartmentName("Innovación Digital");
        // Nota: En una BD real necesitaríamos un Location_ID válido

        Department guardado = departmentService.guardar(nuevoDept);
        System.out.println("Departamento creado: " + guardado.getDepartmentName() + " ID: " + guardado.getId());

        // 2. READ / CONSULTA NEGOCIO
        System.out.println("Buscando departamentos con 'Inno'...");
        List<Department> resultados = departmentService.buscarPorNombreContiene("Inno");
        resultados.forEach(d -> System.out.println(" Encontrado: " + d.getDepartmentName()));

        // 3. DELETE
        System.out.println("Limpiando datos de prueba...");
        departmentService.eliminar(guardado.getId());
        System.out.println("Departamento eliminado correctamente.");

        System.out.println("--- FIN PRUEBAS DEPARTAMENTO ---\n");
    }
}
