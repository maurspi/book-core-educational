package com.maurspi.book_core.factory;

import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.entities.LibroEntity;

public interface ILibroCreator {
    LibroEntity crearLibro(LibroRequest request);
}
