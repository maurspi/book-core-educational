package com.maurspi.book_core.state.impl;

import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.enums.BookCoreErrorCode;
import com.maurspi.book_core.exceptions.business.LibroDisponibilidadErrors;
import com.maurspi.book_core.state.EstadoLibro;

public class PrestadoState implements EstadoLibro {

    @Override
    public void prestar(LibroEntity libro, String amigo) {

        throw new LibroDisponibilidadErrors(BookCoreErrorCode.LIBRO_YA_PRESTADO);
    }

    @Override
    public void devolver(LibroEntity libro) {
        libro.setEstado(new DisponibleState());

        libro.getDatosPrestamo().limpiar();

        //throw new LibroDisponibilidadErrors(BookCoreErrorCode.LIBRO_DISPONIBLE);
        
    }

    @Override
    public String getDatos() {
        return "Prestado";
    }

}
