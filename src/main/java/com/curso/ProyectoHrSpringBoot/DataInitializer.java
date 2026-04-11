package com.curso.ProyectoHrSpringBoot;

import com.curso.ProyectoHrSpringBoot.dominio.Usuario;
import com.curso.ProyectoHrSpringBoot.repositorios.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
@Component
public class DataInitializer implements CommandLineRunner {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder
            passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public void run(String... args) throws Exception {
        // Solo creamos el usuario si no existe
        if (usuarioRepository.findByUsername("admin").isEmpty()) {

            // Encriptamos la contraseña "admin" antes de guardar
            String passCifrada = passwordEncoder.encode("admin");

            Usuario admin = new Usuario("admin", passCifrada, "ADMIN");
            usuarioRepository.save(admin);

            System.out.println("------------------------------------------------------");
            System.out.println("USUARIO 'admin' CREADO CON ÉXITO EN DB 'hr_spring'");
            System.out.println("Password Hash: " + passCifrada);
            System.out.println("------------------------------------------------------");
        }
    }
}
