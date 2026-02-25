package com.maurspi.book_core.state.impl;


import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.entities.embeddable.DatosPrestamo;
import com.maurspi.book_core.enums.BookCoreErrorCode;
import com.maurspi.book_core.exceptions.business.LibroDisponibilidadErrors;
import com.maurspi.book_core.state.EstadoLibro;

public class DisponibleState implements EstadoLibro {

    @Override
    public void prestar(LibroEntity libro, String amigo) {
        if (libro.getDatosPrestamo() == null) { // valido nulo, porq me explotó el endpoint
            libro.setDatosPrestamo(new DatosPrestamo());
        }
        // Asignación de data de prestamo - La idea es no ensuciar Libro con atributos
        // no propios en sí
        // Aplico el ppio de alta cohesión.
        libro.getDatosPrestamo().registrarPrestamo(amigo);
        libro.setEstado(new PrestadoState());// Cambia el estado

    }
   @Override
    public void devolver(LibroEntity libro) {
        // NO preguntes si es nulo.
        // NO intentes limpiar nada (porque no hay nada que limpiar).
        // NO cambies el estado (porque ya es el correcto).

        // Simplemente di: "¡Oiga! Ya lo tengo yo, no me lo puede devolver".
        throw new LibroDisponibilidadErrors(BookCoreErrorCode.LIBRO_DISPONIBLE);
    }
    @Override
    public String getDatos() {
        return "Disponible";
    }

}
