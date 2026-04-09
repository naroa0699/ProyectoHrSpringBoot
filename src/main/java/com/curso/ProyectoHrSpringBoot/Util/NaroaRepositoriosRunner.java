package com.curso.ProyectoHrSpringBoot.Util;
import com.curso.ProyectoHrSpringBoot.dominio.Employee;
import com.curso.ProyectoHrSpringBoot.repositorios.EmployeeRepository;
import com.curso.ProyectoHrSpringBoot.repositorios.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

//@Component
public class NaroaRepositoriosRunner implements CommandLineRunner {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private RegionRepository regionRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n**********************************************************");
        System.out.println("🚀 EJECUCIÓN DEL RUNNER DE: NAROA");
        System.out.println("**********************************************************");

        // NUEVA CONSULTA 1: Buscar empleados que NO tienen departamento asignado
        System.out.println("\n🔍 Empleados sin departamento asignado:");
        List<Employee> sinDepartamento = employeeRepository.findByDepartmentIsNull();
        if (sinDepartamento.isEmpty()) {
            System.out.println(" -> Todos los empleados están asignados a un departamento.");
        } else {
            sinDepartamento.forEach(emp ->
                    System.out.println(" -> " + emp.getFirstName() + " " + emp.getLastName()));
        }

        // NUEVA CONSULTA 2: Buscar empleados cuyo apellido contenga una cadena específica
        String textoBusqueda = "King";
        System.out.println("\n🔍 Buscando empleados con apellido que contiene '" + textoBusqueda + "':");
        employeeRepository.findByLastNameContaining(textoBusqueda).forEach(emp ->
                System.out.println(" -> Hallado: " + emp.getFirstName() + " " + emp.getLastName()));

        // CONSULTA DE CONTEO: Verificar total de regiones
        System.out.println("\n📊 Resumen de la base de datos:");
        System.out.println(" -> Total de regiones registradas: " + regionRepository.count());

        System.out.println("\n**********************************************************");
        System.out.println("✅ FIN DE LAS PRUEBAS DE NAROA");
        System.out.println("**********************************************************\n");
    }
}
