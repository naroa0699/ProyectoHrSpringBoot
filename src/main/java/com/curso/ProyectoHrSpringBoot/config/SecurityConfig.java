package com.curso.ProyectoHrSpringBoot.config;
import com.curso.ProyectoHrSpringBoot.seguridad.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final CustomUserDetailsService userDetailsService;
    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }
    // 1. DEFINIR EL CODIFICADOR DE CONTRASEÑAS
    // BCrypt es el estándar actual. Hash unidireccional con "salt".
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    // 2. CONFIGURAR EL PROVEEDOR DE AUTENTICACIÓN
    // Le decimos a Spring: "Usa mi servicio de BD y este codificador"
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
    // 3. CONFIGURAR LA CADENA DE FILTROS (REGLAS DE ACCESO)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Mantenemos CSRF desactivado por simplicidad
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/index.html", "/styles.css", "/app.js", "/images/**").permitAll()
                        .requestMatchers("/api/**", "/employees.html").authenticated()
                        .anyRequest().authenticated()
                )
                // 1. Habilitamos el Login por Formulario (Para el navegador)
                // Esto redirigirá automáticamente al usuario a una página de login de Spring
                // cuando intente entrar sin permiso.
                .formLogin(form -> form
                        .defaultSuccessUrl("/index.html", true) // A dónde ir tras loguearse
                        .permitAll()
                )
                // 2. Configuramos el Logout (Para el botón Salir)
                .logout(logout -> logout
                        .logoutUrl("/logout") // Spring interceptará esta URL
                        .logoutSuccessUrl("/index.html") // A dónde ir tras salir
                        .invalidateHttpSession(true) // Borrar sesión
                        .deleteCookies("JSESSIONID") // Borrar cookie
                        .permitAll()
                )
                // 3. Mantenemos Basic Auth (Para Postman)
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}

