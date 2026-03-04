package com.maurspi.book_core.state.impl;

import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.enums.BookCoreErrorCode;
import com.maurspi.book_core.exceptions.business.LibroErrors;
import com.maurspi.book_core.state.EstadoLibro;

public class PrestadoState implements EstadoLibro {

    @Override
    public void prestar(LibroEntity libro, String amigo) {

        throw new LibroErrors(BookCoreErrorCode.LIBRO_YA_PRESTADO); //Si está prestado lanzo exception
    }

    @Override
    public void devolver(LibroEntity libro) {
        libro.setEstado(new DisponibleState());

        libro.getDatosPrestamo().limpiar();

        //throw new LibroErrors(BookCoreErrorCode.LIBRO_DISPONIBLE);
        
    }

    @Override
    public String getDatos() {
        return "Prestado";
    }

}
