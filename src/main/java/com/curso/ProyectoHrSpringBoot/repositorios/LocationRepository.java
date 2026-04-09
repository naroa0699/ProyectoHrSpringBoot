package com.curso.ProyectoHrSpringBoot.repositorios;

import com.curso.ProyectoHrSpringBoot.dominio.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 * Interfaz de Repositorio para la entidad Region.
 *
 * @Repository: (Opcional en versiones nuevas, pero recomendable por claridad)
 * Indica a Spring que esta interfaz es un componente de acceso a datos.
 * Permite que Spring capture excepciones de base de datos y las traduzca a excepciones de
Spring.
 */
@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    // JpaRepository<Region, Long>:
    // 1er Genérico (Region): La clase Entidad que gestionará este repositorio.
    // 2do Genérico (Long): El tipo de dato de la Clave Primaria (@Id) de esa entidad.

    // Solo con esto ya tenemos: findAll(), findById(), save(), delete(), count()...
}