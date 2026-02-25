package com.maurspi.book_core.exceptions.business;

import com.maurspi.book_core.enums.BookCoreErrorCode;
import com.maurspi.book_core.exceptions.BookCoreException;

public class LibroDisponibilidadErrors extends BookCoreException{

    public LibroDisponibilidadErrors(BookCoreErrorCode bookCoreErrorCore) {
        super(bookCoreErrorCore.getCode(), bookCoreErrorCore.getMessage());
    } 

}
