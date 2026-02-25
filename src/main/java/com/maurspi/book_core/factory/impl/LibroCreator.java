package com.maurspi.book_core.factory.impl;

import org.springframework.stereotype.Component;
import com.maurspi.book_core.api.request.CrearLibroRequest;
import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.entities.pk.LibroId;
import com.maurspi.book_core.enums.Categoria;
import com.maurspi.book_core.factory.ILibroCreator;

@Component
public class LibroCreator implements ILibroCreator{
    //Columnas que vienen del csv

    private static final String ID = "id";
    //...
   // ...

    @Override
    public LibroEntity crearLibro(CrearLibroRequest request) {
      return LibroEntity.builder()
        .id(new LibroId(request.getIsbn()))
        .titulo(request.getTitulo())
        .autor(request.getAutor())
        .editorial(request.getEditorial())
        .categoria(Categoria.fromString(request.getCategoria()))
        .build();
    }


}
