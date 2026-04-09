package com.curso.ProyectoHrSpringBoot.dominio;

import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;

@Data // Genera getters, setters, toString, y lo más importante: equals() y hashCode()
@NoArgsConstructor // Constructor vacío (Obligatorio)
@AllArgsConstructor // Constructor con argumentos
public class JobHistoryId implements Serializable {

    private Long employee; // Coincide con el nombre del atributo @Id en la entidad JobHistory
    private LocalDate startDate;
}
