package com.curso.ProyectoHrSpringBoot.servicios;

import com.curso.ProyectoHrSpringBoot.dominio.Employee;
import com.curso.ProyectoHrSpringBoot.excepciones.RecursoNoEncontradoException;
import com.curso.ProyectoHrSpringBoot.repositorios.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional(readOnly = true)
    public List<Employee> consultarTodos() {
        logger.info("Solicitando listado completo de empleados...");
        List<Employee> lista = employeeRepository.findAll();
        logger.info("Se han recuperado {} registros de empleados.", lista.size());
        return lista;
    }

    @Transactional(readOnly = true)
    public Optional<Employee> consultarPorId(Long id) {
        logger.info("Buscando empleado con ID: {}", id);
        Optional<Employee> emp = employeeRepository.findById(id);
        if (emp.isPresent()) {
            logger.info("Empleado encontrado: {} {}", emp.get().getFirstName(), emp.get().getLastName());
        } else {
            logger.warn("No se encontró ningún empleado con ID: {}", id);
        }
        return emp;
    }

    @Transactional
    public Employee insertar(Employee empleado) {
        logger.info("Intentando insertar nuevo empleado: {} {}", empleado.getFirstName(), empleado.getLastName());
        try {
            Employee guardado = employeeRepository.save(empleado);
            logger.info("Empleado guardado con éxito. ID asignado: {}", guardado.getId());
            return guardado;
        } catch (Exception e) {
            logger.error("Error crítico al insertar empleado en base de datos", e);
            throw e;
        }
    }

    @Transactional
    public Employee actualizar(Long id, Employee empleadoDetalles) {
        Employee empleadoExistente = employeeRepository.findById(id)
                // Usamos nuestra excepción personalizada
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el empleado con ID: " + id));
        logger.info("Actualizando empleado ID: {}", id);

        empleadoExistente.setFirstName(empleadoDetalles.getFirstName());
        empleadoExistente.setLastName(empleadoDetalles.getLastName());
        empleadoExistente.setEmail(empleadoDetalles.getEmail());
        empleadoExistente.setPhoneNumber(empleadoDetalles.getPhoneNumber());
        empleadoExistente.setHireDate(empleadoDetalles.getHireDate());
        empleadoExistente.setSalary(empleadoDetalles.getSalary());
        empleadoExistente.setCommissionPct(empleadoDetalles.getCommissionPct());
        empleadoExistente.setJob(empleadoDetalles.getJob());
        empleadoExistente.setDepartment(empleadoDetalles.getDepartment());
        empleadoExistente.setManager(empleadoDetalles.getManager());

        Employee actualizado = employeeRepository.save(empleadoExistente);
        logger.info("Empleado ID: {} actualizado con éxito.", id);
        return employeeRepository.save(empleadoExistente);
    }


    @Transactional
    public void borrar(Long id) {
        if (!employeeRepository.existsById(id)) {
            // Lanzamos la excepción específica
            throw new RecursoNoEncontradoException("Imposible borrar. No existe el empleado con  ID: " + id);
        }
        logger.info("Borrando empleado ID: {}", id);
        employeeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Employee> buscarEmpleadosVip(java.math.BigDecimal salarioMinimo) {
        logger.info("Buscando empleados VIP con salario mayor a: {}", salarioMinimo);
        List<Employee> vips = employeeRepository.findBySalaryGreaterThan(salarioMinimo);
        logger.info("Se encontraron {} empleados VIP.", vips.size());
        return vips;
    }
}
