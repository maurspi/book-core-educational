package com.maurspi.book_core.factory.impl;

import org.springframework.stereotype.Component;
import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.entities.pk.LibroId;
import com.maurspi.book_core.enums.Categoria;
import com.maurspi.book_core.factory.ILibroCreator;
import com.maurspi.book_core.state.impl.DisponibleState;

@Component
public class LibroCreator implements ILibroCreator{

    @Override
    public LibroEntity crearLibro(LibroRequest request) {
      return LibroEntity.builder()//-->BUILDER Para construir el objeto de forma legible
        .id(new LibroId(request.getIsbn()))
        .titulo(request.getTitulo())
        .autor(request.getAutor())
        .editorial(request.getEditorial())
        .categoria(Categoria.fromString(request.getCategoria()))
        .estado(new DisponibleState())  // PATRÓN STATE inicia el libro en estado disponible
        .build();
    }


}
