package com.maurspi.book_core.exceptions.business;

import com.maurspi.book_core.enums.BookCoreErrorCode;
import com.maurspi.book_core.exceptions.BookCoreException;

public class LibroErrors extends BookCoreException{

    public LibroErrors(BookCoreErrorCode bookCoreErrorCore) {
        super(bookCoreErrorCore.getCode(), bookCoreErrorCore.getMessage());
    } 

}
