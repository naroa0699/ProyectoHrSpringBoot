package com.curso.ProyectoHrSpringBoot.excepciones;

// Extendemos de RuntimeException para que no nos obligue a usar try-catch en cada llamada
public class RecursoNoEncontradoException extends RuntimeException {
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}