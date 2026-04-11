package com.curso.ProyectoHrSpringBoot.dominio;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "app_users") // Usamos un nombre distinto para no confundir con 'employees'
@Data
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String username;
    @Column(nullable = false)
    private String password; // Aquí guardaremos el HASH, no el texto plano
    private String role; // Ej: "ADMIN", "USER"
    // Constructor helper
    public Usuario(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
}

