package com.maurspi.book_core.factory;

import com.maurspi.book_core.api.request.CrearLibroRequest;
import com.maurspi.book_core.entities.LibroEntity;

public interface ILibroCreator {
    LibroEntity crearLibro(CrearLibroRequest request);
}
