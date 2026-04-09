package com.curso.ProyectoHrSpringBoot.controller;
import com.curso.ProyectoHrSpringBoot.dominio.Employee;
import com.curso.ProyectoHrSpringBoot.servicios.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para la gestión de Empleados.
 * Expone los recursos bajo la ruta base /api/employees.
 */
@RestController // Indica que esta clase maneja peticiones HTTP y la respuesta es JSON (no una vista HTML).
        @RequestMapping("/api/employees") // Define el prefijo de URL común para todos los métodos de esta clase.
        public class EmployeeController {
            private final EmployeeService employeeService;
            /**
             * Inyección de dependencias por constructor.
             * Spring Boot instancia automáticamente el EmployeeService y lo pasa aquí.
             * Esto es una buena práctica para garantizar la inmutabilidad y facilitar los tests
             */
            public EmployeeController(EmployeeService employeeService) {
                this.employeeService = employeeService;
            }
            // ... Los métodos de los endpoints se definen a continuación ...
    /**
     * Endpoint para listar todos los empleados.
     * Método HTTP: GET
     * Ruta: /api/employees
     * SQL Generado: SELECT * FROM employees;
     */
    @GetMapping // Mapea las peticiones GET a este método.
    public List<Employee> getAllEmployees() {
        // La capa de servicio gestiona la transacción (readOnly=true)
        return employeeService.consultarTodos();
    }
    /**
     * Endpoint para buscar un empleado por su ID.
     * Método HTTP: GET
     * Ruta: /api/employees/{id}
     * @param id Variable de ruta capturada de la URL.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        // @PathVariable vincula el {id} de la URL con el parámetro del método
        // Retornamos ResponseEntity para controlar el código de estado HTTP (200 OK o 404 Not Found).
        try {
            Optional<Employee> employee = employeeService.consultarPorId(id);
            return ResponseEntity.ok(employee.get());
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Endpoint para contratar (crear) un nuevo empleado.
     * Método HTTP: POST
     * Ruta: /api/employees
     * SQL Generado: INSERT INTO employees (first_name, email, hire_date, ...) VALUES (...);
     */
    @PostMapping // Mapea peticiones POST (usadas para crear recursos).
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
    /* @RequestBody: Fundamental. Le dice a Spring que busque en el cuerpo (body)
    de la petición HTTP y convierta el JSON recibido a una instancia de la clase Employee.
    */
        Employee newEmployee = employeeService.insertar(employee);

        // Retornamos estado 201 CREATED según las buenas prácticas REST
        return ResponseEntity.status(HttpStatus.CREATED).body(newEmployee);
    }

    /**
     * Endpoint para actualizar la información de un empleado existente.
     * Método HTTP: PUT
     * Ruta: /api/employees/{id}
     * SQL Generado: UPDATE employees SET salary = ?, email = ? ... WHERE employee_id = ?;
     */
    @PutMapping("/{id}") // PUT se utiliza para actualizaciones completas o idempotentes.
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody
    Employee employeeDetails) {

        try {
            // El servicio se encarga de buscar, setear los nuevos valores y hacer el save().
            // Al estar anotado con @Transactional en el servicio, el commit es automático al finalizar.
            Employee updatedEmployee = employeeService.actualizar(id, employeeDetails);
            return ResponseEntity.ok(updatedEmployee);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    /**
     * Endpoint para eliminar un empleado.
     * Método HTTP: DELETE
     * Ruta: /api/employees/{id}
     * SQL Generado: DELETE FROM employees WHERE employee_id = ?;
     */
    @DeleteMapping("/{id}") // Mapea peticiones DELETE.
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.borrar(id);
            // Retornamos 204 No Content, indicando que la acción fue exitosa pero no hay cuerpo de respuesta.
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


}


