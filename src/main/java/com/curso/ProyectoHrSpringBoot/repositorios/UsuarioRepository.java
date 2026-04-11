package com.curso.ProyectoHrSpringBoot.repositorios;

import com.curso.ProyectoHrSpringBoot.dominio.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Metodo: Spring crea la consulta "SELECT * FROM app_users WHERE username = ?"
    Optional<Usuario> findByUsername(String username);
}
