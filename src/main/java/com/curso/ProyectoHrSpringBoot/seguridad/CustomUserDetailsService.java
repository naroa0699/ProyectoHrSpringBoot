package com.curso.ProyectoHrSpringBoot.seguridad;
import com.curso.ProyectoHrSpringBoot.dominio.Usuario;
import com.curso.ProyectoHrSpringBoot.repositorios.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;
    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws
            UsernameNotFoundException {
        // 1. Buscamos el usuario en nuestra BD
        Usuario appUser = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " +
                        username));
        // 2. Convertimos nuestro 'Usuario' al 'UserDetails' que entiende Spring Security
        return User.builder()
                .username(appUser.getUsername())
                .password(appUser.getPassword()) // Spring verificará este hash
                .roles(appUser.getRole())
                .build();
    }
}

